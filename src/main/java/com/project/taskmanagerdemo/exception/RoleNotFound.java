package com.project.taskmanagerdemo.exception;

public class RoleNotFound extends RuntimeException {
    public RoleNotFound(String roleName) {
        super("ROLE " + roleName + " IS NOT VALID");
    }
}
