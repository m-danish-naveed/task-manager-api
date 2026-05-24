package com.example.task_manager_api.Service;

import com.example.task_manager_api.Dtos.UserDtos.UserRegistrationDto;
import com.example.task_manager_api.Dtos.UserDtos.UserResponseDto;
import com.example.task_manager_api.Entity.User;
import com.example.task_manager_api.Exception.ResourceNotFoundException;
import com.example.task_manager_api.Exception.UserAlreadyExistsException;
import com.example.task_manager_api.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Professional constructor injection
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponseDto registerUser(UserRegistrationDto registrationDto) {
        // 1. Check if username is already taken
        if (userRepository.findByUsername(registrationDto.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException("The username '" + registrationDto.getUsername() + "' is already taken.");
        }

        // 2. Create entity and hash the raw password securely
        User user = new User();
        user.setUsername(registrationDto.getUsername());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));

        // 3. Save to PostgreSQL
        User savedUser = userRepository.save(user);

        // 4. Return secure outbound DTO
        return mapToResponseDto(savedUser);
    }

    // Professional helper method to isolate mapping logic
    private UserResponseDto mapToResponseDto(User user) {
        return new UserResponseDto(user.getId(), user.getUsername());
    }

    public UserResponseDto getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
        return mapToResponseDto(user);
    }

    // Other methods (e.g., findById, authenticate)
}

