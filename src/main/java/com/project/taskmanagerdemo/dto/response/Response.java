package com.project.taskmanagerdemo.dto.response;

public record Response<T>(boolean status, String message, T data) {}
