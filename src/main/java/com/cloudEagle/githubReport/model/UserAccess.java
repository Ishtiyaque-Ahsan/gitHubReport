package com.cloudEagle.githubReport.model;

import lombok.Data;

import java.util.List;

@Data

public class UserAccess {
    private String username;
    private List<RepoAccess> repositories;

}

class RepoAccess {
    private String name;
    private String permission;
}