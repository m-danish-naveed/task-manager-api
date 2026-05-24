package com.example.task_manager_api.Controller;

import com.example.task_manager_api.Dtos.UserDtos.UserLoginDto;
import com.example.task_manager_api.Dtos.UserDtos.UserRegistrationDto;
import com.example.task_manager_api.Dtos.UserDtos.UserResponseDto;
import com.example.task_manager_api.Dtos.ApiResponse;
import com.example.task_manager_api.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    public UserController(UserService userService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponseDto>> registerUser(@Valid @RequestBody UserRegistrationDto registrationDto) {
        UserResponseDto data = userService.registerUser(registrationDto);
        ApiResponse<UserResponseDto> response = ApiResponse.success(HttpStatus.CREATED, "User registered successfully", data);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> loginUser(@Valid @RequestBody UserLoginDto loginDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
        );

        ApiResponse<String> response = ApiResponse.success(HttpStatus.OK, "User authenticated successfully!", "Session established successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserResponseDto>> getUserProfile(Authentication authentication) {
        // authentication.getName() automatically retrieves the username of whoever is logged in
        UserResponseDto data = userService.getUserByUsername(authentication.getName());
        ApiResponse<UserResponseDto> response = ApiResponse.success(HttpStatus.OK, "User profile retrieved successfully", data);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}