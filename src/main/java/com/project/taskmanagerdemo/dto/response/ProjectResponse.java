package com.project.taskmanagerdemo.dto.response;

public record ProjectResponse(
        String name,
        String description,
        String url,
        int stars,
        int forks,
        String language,
        String languageColor
) {
}