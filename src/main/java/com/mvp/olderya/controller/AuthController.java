package com.mvp.olderya.controller;
 
 import com.mvp.olderya.service.AuthService;
 import io.swagger.v3.oas.annotations.Operation;
 import io.swagger.v3.oas.annotations.tags.Tag;
 import lombok.RequiredArgsConstructor;
 import org.springframework.http.ResponseEntity;
 import org.springframework.web.bind.annotation.PostMapping;
 import org.springframework.web.bind.annotation.RequestMapping;
 import org.springframework.web.bind.annotation.RestController;
 
 @RestController
 @RequestMapping("/api/auth")
 @RequiredArgsConstructor
 @Tag(name = "Authentication", description = "Endpoints for authentication")
 public class AuthController {
 
     private final AuthService authService;
 
     @PostMapping("/login")
     @Operation(summary = "Login user")
     public ResponseEntity<String> login() {
         // Placeholder
         return ResponseEntity.ok("Login successful");
     }
 }
