package com.project.taskmanagerdemo.controller;


import com.project.taskmanagerdemo.dto.response.ContributionResponse;
import com.project.taskmanagerdemo.dto.response.ProjectResponse;
import com.project.taskmanagerdemo.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/github")
@RequiredArgsConstructor
public class GithubController {
    private final ProjectService projectService;

    @GetMapping("/pinned-repositories")
    @Cacheable(
            value = "github-pinned-projects",
            key = "'happy-bmo'"
    )
    public List<ProjectResponse> getPinnedProjects() {
        return projectService.getPinnedProjects();
    }

    @GetMapping("/contributions")
    @Cacheable(
            value = "github-contributions",
            key = "'happy-bmo'",
            unless = "#result == null"
    )
    public ContributionResponse getContributions() {
        return projectService.getCurrentYearContributions();
    }
}
