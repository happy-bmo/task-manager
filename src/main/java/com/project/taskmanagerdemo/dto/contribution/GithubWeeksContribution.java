package com.project.taskmanagerdemo.dto.contribution;

import java.util.List;

public record GithubWeeksContribution(
        List<GithubContributionDay> contributionDays
) {
}
