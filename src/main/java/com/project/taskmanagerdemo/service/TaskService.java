package com.project.taskmanagerdemo.service;

import com.project.taskmanagerdemo.dto.request.TaskRequest;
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
    private final TaskRepository taskRepository;

    @PreAuthorize("hasAuthority('TASK_READ')")
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @PreAuthorize("hasAuthority('TASK_READ')")
    public Task findById(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFound(id));
    }

    @PreAuthorize("hasAuthority('TASK_READ')")
    public List<Task> searchByTitle(String title) {
        if (title.isEmpty()) {
            throw new TaskNotFound(title);
        }
        return taskRepository.findByTitleContaining(title);
    }

    @PreAuthorize("hasAuthority('TASK_CREATE')")
    public Task save(TaskRequest request) {
        Task task = new Task();

        task.setTitle(request.title());
        task.setDescription(request.description());

        return taskRepository.save(task);
    }

    @PreAuthorize("hasAuthority('TASK_UPDATE')")
    public Task update(Long id,TaskRequest request) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new TaskNotFound(id));

        task.setTitle(request.title());
        task.setDescription(request.description());

        return taskRepository.save(task);
    }

    @PreAuthorize("hasAuthority('TASK_DELETE')")
    public void delete(Long id)  {
        String username = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();

        Task task = taskRepository.findById(id).orElseThrow(() -> new TaskNotFound(id));

        if(!task.getCreatedBy().equals(username)) {
            throw new AccessDeniedException("DONT HAVE PERMISSION");
        }

        taskRepository.deleteById(id);
    }
}
