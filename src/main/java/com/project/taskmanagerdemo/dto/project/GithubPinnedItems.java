package com.project.taskmanagerdemo.dto.project;

import java.util.List;

public record GithubPinnedItems(
        List<GithubPinnedNode> nodes
) {
}
