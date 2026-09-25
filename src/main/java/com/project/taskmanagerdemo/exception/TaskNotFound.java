package com.project.taskmanagerdemo.exception;

public class TaskNotFound extends RuntimeException{
    public TaskNotFound(String title) {
        super("TASK TITLE: " + title + " NOT FOUND");
    }
    public TaskNotFound(Long id) {
        super("TASK " + id + " NOT FOUND");
    }
}
