package com.project.taskmanagerdemo.exception;

public class TaskNotFound extends RuntimeException{
    public TaskNotFound(String message) {
        super(message);
    }
}
