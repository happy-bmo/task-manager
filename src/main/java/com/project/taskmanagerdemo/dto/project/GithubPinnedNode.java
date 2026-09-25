package com.project.taskmanagerdemo.dto.project;

public record GithubPinnedNode(
        String name,
        String description,
        String url,
        int stargazerCount,
        int forkCount,
        GithubPrimaryLanguage primaryLanguage
) {
}
