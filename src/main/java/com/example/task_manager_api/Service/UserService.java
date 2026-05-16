package com.example.task_manager_api.Service;

import com.example.task_manager_api.Entity.User;
import com.example.task_manager_api.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(User user) {
        // Logic to register user (consider hashing passwords)
        return userRepository.save(user);
    }

    // Other methods (e.g., findById, authenticate)
}

