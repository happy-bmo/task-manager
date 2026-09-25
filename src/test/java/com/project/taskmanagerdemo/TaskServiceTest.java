package com.project.taskmanagerdemo;

import com.project.taskmanagerdemo.dto.request.TaskRequest;
import com.project.taskmanagerdemo.entity.Task;
import com.project.taskmanagerdemo.exception.TaskNotFound;
import com.project.taskmanagerdemo.repository.TaskRepository;
import com.project.taskmanagerdemo.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void shouldFindAllTask() {
        // Test có ít nhất 2 phần tử
        List<Task> tasks = List.of(new Task(), new Task());

        when(taskRepository.findAll()).thenReturn(tasks);

        List<Task> result = taskService.findAll();

        assertEquals(2, result.size());
        verify(taskRepository).findAll();
    }

    @Test
    void shouldThrowWhenTaskNotFound() {
        when(taskRepository.findById(999L)).thenReturn(Optional.empty());

        TaskNotFound exception = assertThrows(TaskNotFound.class, () -> taskService.findById(999L));

        assertEquals("TASK ID 999 NOT EXIST", exception.getMessage());

        verify(taskRepository).findById(999L);
    }

    @Test
    void shouldUpdate() {
        Long taskId = 1L;

        Task existingTask = new Task();
        existingTask.setTitle("Old title");
        existingTask.setDescription("Old desc");

        TaskRequest request = new TaskRequest("New title", "New desc");

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));

        taskService.update(taskId, request);

        ArgumentCaptor<Task> captor =
                ArgumentCaptor.forClass(Task.class);

        verify(taskRepository).save(captor.capture());

        Task updatedTask = captor.getValue();

        assertEquals("New title", updatedTask.getTitle());
        assertEquals("New desc", updatedTask.getDescription());
    }

    @Test
    void shouldCreateTask() {
       TaskRequest request = new TaskRequest("Mock test", "Test 123");

       Task savedTask = new Task();
       savedTask.setTitle("Mock test");
       savedTask.setDescription("Test 123");

       when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

       Task result = taskService.save(request);

       assertEquals("Mock test", result.getTitle());
       assertEquals("Test 123", result.getDescription());

       verify(taskRepository).save(any(Task.class));
    }

}
