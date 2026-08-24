package com.cloudEagle.githubReport.service;

import com.cloudEagle.githubReport.client.GitHubClient;
import com.cloudEagle.githubReport.model.RepoDTO;
import com.cloudEagle.githubReport.model.UserDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;

@Service
public class GitHubService {

    private final GitHubClient gitHubClient;

    public GitHubService(GitHubClient gitHubClient) {
        this.gitHubClient = gitHubClient;
    }

    @Cacheable("accessReport")
    public Map<String, Object> getAccessReport(String org) {

        List<RepoDTO> repos = gitHubClient.getRepos(org);
        System.out.println(repos);
        Map<String, List<RepoDTO>> userAccessMap = new ConcurrentHashMap<>();

        ExecutorService executor = Executors.newFixedThreadPool(10);

        List<CompletableFuture<Void>> futures = new ArrayList<>();



        for (RepoDTO repo : repos) {

            String repoName = String.valueOf(repo.getName());
            if (repoName == null || repoName.equals("null")) continue;

            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                try {

                    List<UserDTO> collaborators =
                            gitHubClient.getCollaborators(org, repoName);

                    for (UserDTO user : collaborators) {

                        String username = String.valueOf(user.getLogin());

                        UserDTO permissions =
                                (UserDTO) user.getPermissions();

                        String access = resolvePermission(permissions);

                        userAccessMap
                                .computeIfAbsent(username, k -> new ArrayList<>())
                                .add((RepoDTO) Map.of(
                                        "repository", repoName,
                                        "permission", access
                                ));
                    }

                } catch (Exception e) {
                    System.err.println("Error processing repo: " + repoName);
                    e.printStackTrace();
                }

            }, executor);

            futures.add(future);
        }

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        executor.shutdown();

        return Map.of("users", userAccessMap);
    }

    private String resolvePermission(UserDTO permissions) {
        if (permissions == null) return "read";

//        if (Boolean.TRUE.equals(permissions.get("admin")) return "admin";
//        if (Boolean.TRUE.equals(permissions.get("push"))) return "write";

        return "read";
    }
}