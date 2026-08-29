package com.project.taskmanagerdemo.service;

import com.project.taskmanagerdemo.entity.Role;
import com.project.taskmanagerdemo.exception.RoleNotFound;
import com.project.taskmanagerdemo.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;

    public Role findByName(String name) {
        return roleRepository.findByRoleName(name).orElseThrow(() -> new RoleNotFound("ROLE NOT FOUND"));
    }
}
