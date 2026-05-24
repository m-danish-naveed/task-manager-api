package com.example.task_manager_api.Service;

import com.example.task_manager_api.Dtos.TaskDtos.TaskRequestDto;
import com.example.task_manager_api.Dtos.TaskDtos.TaskResponseDto;
import com.example.task_manager_api.Entity.Task;
import com.example.task_manager_api.Entity.User;
import com.example.task_manager_api.Exception.ResourceNotFoundException;
import com.example.task_manager_api.Repository.TaskRepository;
import com.example.task_manager_api.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TaskResponseDto createTask(TaskRequestDto taskRequestDto) {
        // Fetch the managing user or throw a 404
        User user = userRepository.findById(taskRequestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + taskRequestDto.getUserId()));

        Task task = new Task();
        task.setTitle(taskRequestDto.getTitle());
        task.setCompleted(false); // Default to incomplete on creation
        task.setUser(user);

        Task savedTask = taskRepository.save(task);
        return mapToResponseDto(savedTask);
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDto> getTasksByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with ID: " + userId);
        }

        // Professional use of Java Streams to map a list cleanly
        return taskRepository.findByUserId(userId).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public TaskResponseDto toggleTaskCompletion(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with ID: " + taskId));

        // Toggle status
        task.setCompleted(!task.isCompleted());
        Task updatedTask = taskRepository.save(task);

        return mapToResponseDto(updatedTask);
    }

    @Transactional
    public void deleteTask(Long taskId) {
        if (!taskRepository.existsById(taskId)) {
            throw new ResourceNotFoundException("Cannot delete. Task not found with ID: " + taskId);
        }
        taskRepository.deleteById(taskId);
    }

    private TaskResponseDto mapToResponseDto(Task task) {
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.isCompleted(),
                task.getUser().getId()
        );
    }
}
