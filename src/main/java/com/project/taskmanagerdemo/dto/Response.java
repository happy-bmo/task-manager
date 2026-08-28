package com.project.taskmanagerdemo.dto;

public record Response<T>(boolean status, String message, T data) {}
