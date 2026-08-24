package com.cloudEagle.githubReport.model;


import java.util.Map;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.Getter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@Getter
public class UserDTO {
    private String login;
    private Map<String, Boolean> permissions;

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public Map<String, Boolean> getPermissions() { return permissions; }
    public void setPermissions(Map<String, Boolean> permissions) {
        this.permissions = permissions;
    }
}
