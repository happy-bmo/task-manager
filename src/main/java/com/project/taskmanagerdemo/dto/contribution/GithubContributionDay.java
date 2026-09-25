package com.project.taskmanagerdemo.dto.contribution;

import java.time.LocalDate;

public record GithubContributionDay(
        LocalDate date,
        int contributionCount,
        String color
) {
}
