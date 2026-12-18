
package com.example.demo.controller;

import com.example.demo.dto.UserLoginDto;
import com.example.demo.dto.UserRegisterDto;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import com.example.demo.service.JwtService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;

    public UserController(
            UserService userService,
            JwtService jwtService) {

        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @Valid @RequestBody UserRegisterDto dto) {

        User user = userService.registerUser(dto);

        Map<String, Object> response = Map.of(
                "message", "User registered successfully",
                "id", user.getId(),
                "fullName", user.getFullName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginUser(
            @Valid @RequestBody UserLoginDto dto) {

        User user = userService.loginUser(dto);

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );

        Map<String, Object> response = Map.of(
                "message", "Login successful",
                "fullName", user.getFullName(),
                "email", user.getEmail(),
                "role", user.getRole(),
                "token", token
        );

        return ResponseEntity.ok(response);
    }
}
