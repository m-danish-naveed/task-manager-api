package com.example.task_manager_api.Dtos;


import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;

public class ApiResponse<T> {
    private boolean success;
    private int statusCode;      // The JSON payload will still see the clean integer (e.g. 201)
    private String statusName;   // Optional addition: shows "CREATED" or "OK" to make it even more informative
    private String message;
    private T data;
    private LocalDateTime timestamp;

    // Updated Constructor to take HttpStatus enum instead of raw int
    public ApiResponse(boolean success, HttpStatus status, String message, T data) {
        this.success = success;
        this.statusCode = status.value(); // System automatically converts HttpStatus.CREATED to 201
        this.statusName = status.name();  // System automatically converts to "CREATED"
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    // Updated static helper method for clean controller generation
    public static <T> ApiResponse<T> success(HttpStatus status, String message, T data) {
        return new ApiResponse<>(true, status, message, data);
    }

    // Getters
    public boolean isSuccess() { return success; }
    public int getStatusCode() { return statusCode; }
    public String getStatusName() { return statusName; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
