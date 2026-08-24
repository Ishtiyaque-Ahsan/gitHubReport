package com.cloudEagle.githubReport.controller;

import com.cloudEagle.githubReport.service.GitHubService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ReportController {

    private final GitHubService service;

    public ReportController(GitHubService service) {
        this.service = service;
    }

    @GetMapping("/access-report")
    public Map<String, Object> getReport(@RequestParam String org) {
        return service.getAccessReport(org);
    }
}