package com.example.task_manager_api.Repository;

import com.example.task_manager_api.Entity.Task;
import com.example.task_manager_api.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
    // This tells Spring Data JPA to automatically write: SELECT * FROM tasks WHERE user_id = ?
    List<Task> findByUserId(Long userId);
}
