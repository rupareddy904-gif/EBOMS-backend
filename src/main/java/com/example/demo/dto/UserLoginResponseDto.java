
package com.example.demo.dto;

public class UserLoginResponseDto {

    private String message;
    private String fullName;
    private String email;
    private String role;

    public UserLoginResponseDto(
            String message,
            String fullName,
            String email,
            String role) {

        this.message = message;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public String getMessage() {
        return message;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}
