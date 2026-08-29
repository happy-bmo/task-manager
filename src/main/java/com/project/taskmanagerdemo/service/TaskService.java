package com.project.taskmanagerdemo.service;

import com.project.taskmanagerdemo.dto.TaskRequest;
import com.project.taskmanagerdemo.entity.Task;
import com.project.taskmanagerdemo.exception.TaskNotFound;
import com.project.taskmanagerdemo.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository _taskRepository;

    @PreAuthorize("hasAuthority('TASL_READ')")
    public List<Task> findAll() {
        return _taskRepository.findAll();
    }

    @PreAuthorize("hasAuthority('TASL_READ')")
    public Task findById(Long id) {
        return _taskRepository.findById(id).orElseThrow(() -> new TaskNotFound("TASK ID " + id + " NOT EXIST"));
    }

    @PreAuthorize("hasAuthority('TASL_READ')")
    public List<Task> searchByTitle(String title) {
        if (title.isEmpty()) {
            throw new TaskNotFound("TITLE CAN NOT EMPTY");
        }
        return _taskRepository.findByTitleContaining(title);
    }

    @PreAuthorize("hasAuthority('TASL_CREATE')")
    public Task save(TaskRequest request) {
        Task task = new Task();

        task.setTitle(request.title());
        task.setDescription(request.description());

        return _taskRepository.save(task);
    }

    @PreAuthorize("hasAuthority('TASL_UPDATE')")
    public Task update(Long id,TaskRequest request) {
        Task task = _taskRepository.findById(id).orElseThrow(() -> new TaskNotFound("TASK ID " + id + " NOT EXIST"));

        task.setTitle(request.title());
        task.setDescription(request.title());

        return _taskRepository.save(task);
    }

    @PreAuthorize("hasAuthority('TASL_DELETE')")
    public void delete(Long id)  {
        String username = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();

        Task task = _taskRepository.findById(id).orElseThrow(() -> new TaskNotFound("TASK ID " + id + " NOT EXIST"));

        if(!task.getCreatedBy().equals(username)) {
            throw new AccessDeniedException("DONT HAVE PERMISSION");
        }

        _taskRepository.deleteById(id);
    }
}
