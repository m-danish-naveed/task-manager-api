package com.example.task_manager_api.Controller;

import com.example.task_manager_api.Dtos.TaskDtos.TaskRequestDto;
import com.example.task_manager_api.Dtos.TaskDtos.TaskResponseDto;
import com.example.task_manager_api.Entity.Task;
import com.example.task_manager_api.Service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody TaskRequestDto taskRequestDto) {
        TaskResponseDto response = taskService.createTask(taskRequestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskResponseDto>> getTasksByUser(@PathVariable Long userId) {
        List<TaskResponseDto> tasks = taskService.getTasksByUserId(userId);
        return ResponseEntity.ok(tasks);
    }

    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TaskResponseDto> toggleTask(@PathVariable Long id) {
        TaskResponseDto response = taskService.toggleTaskCompletion(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build(); // Returns a professional 204 No Content status
    }
}

