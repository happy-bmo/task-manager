package com.project.taskmanagerdemo.service;

import com.project.taskmanagerdemo.client.GithubClient;
import com.project.taskmanagerdemo.dto.github.GithubProperties;
import com.project.taskmanagerdemo.dto.response.ContributionResponse;
import com.project.taskmanagerdemo.dto.contribution.Contributions;
import com.project.taskmanagerdemo.dto.project.GithubPinnedNode;
import com.project.taskmanagerdemo.dto.response.ProjectResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {
    private final GithubClient githubClient;
    private final GithubProperties githubProperties;

    public List<ProjectResponse> getPinnedProjects() {
        var response = githubClient.getPinnedRepositories(githubProperties.username());

        return response.data()
                .user()
                .pinnedItems()
                .nodes()
                .stream()
                .map(this::toProjectResponse)
                .toList();
    }

    private ProjectResponse toProjectResponse(
            GithubPinnedNode repository
    ) {
        var language = repository.primaryLanguage();

        return new ProjectResponse(
                repository.name(),
                repository.description(),
                repository.url(),
                repository.stargazerCount(),
                repository.forkCount(),
                language != null ? language.name() : null,
                language != null ? language.color() : null
        );
    }

    public ContributionResponse getCurrentYearContributions() {
        var now = OffsetDateTime.now(ZoneOffset.UTC);

        var from = now
                .withDayOfYear(1)
                .toLocalDate()
                .atStartOfDay()
                .atOffset(ZoneOffset.UTC);

        var response = githubClient.getContributions(
                githubProperties.username(),
                from,
                now
        );

        var user = response.data().user();

        var contributions = user.contributionsCollection()
                .contributionCalendar()
                .weeks()
                .stream()
                .flatMap(week -> week.contributionDays().stream())
                .map(day -> new Contributions(
                        day.date().toString(),
                        day.contributionCount(),
                        day.color()
                ))
                .toList();

        return new ContributionResponse(
                user.login(),
                user.contributionsCollection().contributionCalendar().totalContributions(),
                contributions
        );
    }
}