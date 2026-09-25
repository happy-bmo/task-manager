package com.project.taskmanagerdemo.dto.contribution;

public record GithubUser(
        String login,
        GithubContributionsCollection contributionsCollection
) {
}
