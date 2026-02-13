package com.mvp.olderya.controller;
 
 import com.mvp.olderya.dto.request.UserRequest;
 import com.mvp.olderya.dto.response.UserResponse;
 import com.mvp.olderya.service.UserService;
 import io.swagger.v3.oas.annotations.Operation;
 import io.swagger.v3.oas.annotations.tags.Tag;
 import jakarta.validation.Valid;
 import lombok.RequiredArgsConstructor;
 import org.springframework.http.HttpStatus;
 import org.springframework.http.ResponseEntity;
 import org.springframework.web.bind.annotation.*;
 
 import java.util.List;
 
 @RestController
 @RequestMapping("/api/users")
 @RequiredArgsConstructor
 @Tag(name = "Users", description = "Endpoints for managing users")
 public class UserController {
 
     private final UserService userService;
 
     @PostMapping
     @Operation(summary = "Create a new user")
     public ResponseEntity<UserResponse> create(@RequestBody @Valid UserRequest request) {
         return new ResponseEntity<>(userService.create(request), HttpStatus.CREATED);
     }
 
     @GetMapping
     @Operation(summary = "Get all users")
     public ResponseEntity<List<UserResponse>> findAll() {
         return ResponseEntity.ok(userService.findAll());
     }
 
     @GetMapping("/{id}")
     @Operation(summary = "Get user by ID")
     public ResponseEntity<UserResponse> findById(@PathVariable Long id) {
         return ResponseEntity.ok(userService.findById(id));
     }
 }
