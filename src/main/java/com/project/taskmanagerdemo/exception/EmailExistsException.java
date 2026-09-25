package com.project.taskmanagerdemo.exception;

public class EmailExistsException extends RuntimeException {
    public EmailExistsException(String email) {
        super("EMAIL: " + email + " EXISTS");
    }
}
