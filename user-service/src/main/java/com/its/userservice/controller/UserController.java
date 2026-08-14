package com.its.userservice.controller;

import com.its.userservice.dto.IssueDTO;
import com.its.userservice.dto.LoginRequest;
import com.its.userservice.entity.User;
import com.its.userservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "APIs for managing users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    @Operation(summary = "Create a new user (Sign Up)")
    public ResponseEntity<Map<String, Object>> createUser(@RequestBody User user) {
        User created = userService.createUser(user);
        Map<String, Object> response = Map.of(
                "message", "Your account is created successfully",
                "userId", created.getUserId(),
                "loginUrl", "/api/users/login"
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Retrieve all users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Retrieve a specific user by ID")
    public ResponseEntity<User> getUserById(@PathVariable Integer userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate a user and log them in")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        Map<String, Object> response = userService.login(loginRequest.getEmail(), loginRequest.getPassword());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/issues")
    @Operation(summary = "Retrieve issues assigned to a user by user ID (Inter-service communication)")
    public ResponseEntity<List<IssueDTO>> getIssuesByUserId(@PathVariable Integer userId) {
        return ResponseEntity.ok(userService.getIssuesByUserId(userId));
    }

    @GetMapping("/username/{username}/issues")
    @Operation(summary = "Retrieve issues assigned to a user by username (Inter-service communication)")
    public ResponseEntity<List<IssueDTO>> getIssuesByUsername(@PathVariable String username) {
        return ResponseEntity.ok(userService.getIssuesByUsername(username));
    }
}
