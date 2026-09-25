package com.project.taskmanagerdemo.dto.contribution;

import java.util.List;

public record GithubContributionCalendar(
    int totalContributions,
    List<GithubWeeksContribution> weeks
) {
}
