package com.example.task_manager_api.Dtos.UserDtos;

public class UserResponseDto {
    private Long id;
    private String username;

    // Constructors
    public UserResponseDto() {}

    public UserResponseDto(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return "UserResponseDto{" +
                "id=" + id +
                ", username='" + username + '\'' +
                '}';
    }
}
