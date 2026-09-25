package com.project.taskmanagerdemo.exception;

public class AccountNotFound extends RuntimeException {
    public AccountNotFound(Long id) {
        super("ACCOUNT ID: " + id + " NOT FOUND");
    }
}
