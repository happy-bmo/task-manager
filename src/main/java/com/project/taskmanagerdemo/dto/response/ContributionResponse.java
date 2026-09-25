package com.project.taskmanagerdemo.dto.response;

import com.project.taskmanagerdemo.dto.contribution.Contributions;

import java.util.List;

public record ContributionResponse(
        String username,
        int totalContributions,
        List<Contributions> contributions
) {
}
