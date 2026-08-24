package com.cloudEagle.githubReport.client;


import com.cloudEagle.githubReport.model.RepoDTO;
import com.cloudEagle.githubReport.model.UserDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.core.ParameterizedTypeReference;

import java.util.*;

@Component
public class GitHubClient {

    private final WebClient webClient;

    public GitHubClient(WebClient webClient) {
        this.webClient = webClient;
    }


    public List<RepoDTO> getRepos(String org) {
        List<RepoDTO> allRepos = new ArrayList<>();
        int page = 1;

        while (true) {
            final int currentPage = page;
            List<RepoDTO> repos = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/orgs/{org}/repos")
                            .queryParam("per_page", 100)
                            .queryParam("page", currentPage)
                            .build(org))
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<List<RepoDTO>>() {})
                    .block();

            if (repos == null || repos.isEmpty()) break;

            allRepos.addAll(repos);
            page++;
        }

        return allRepos;
    }
    public List<UserDTO> getCollaborators(String org, String repo) {
        List<UserDTO> allUsers = new ArrayList<>();
        int page = 1;

        while (true) {
            final int currentPage = page;
            List<UserDTO> users = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/repos/{org}/{repo}/collaborators")
                            .queryParam("per_page", 100)
                            .queryParam("page", currentPage)
                            .build(org, repo))
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<List<UserDTO>>() {})
                    .block();

            if (users == null || users.isEmpty()) break;

            allUsers.addAll(users);
            page++;
        }

        return allUsers;
    }
}
