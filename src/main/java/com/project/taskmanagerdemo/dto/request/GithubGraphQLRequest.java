package com.project.taskmanagerdemo.dto.request;

import java.util.Map;

public record GithubGraphQLRequest(
        String query,
        Map<String, Object> variables
){
}
