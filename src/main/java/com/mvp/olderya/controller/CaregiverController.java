package com.mvp.olderya.controller;
 
 import com.mvp.olderya.dto.request.CaregiverRequest;
 import com.mvp.olderya.dto.response.CaregiverResponse;
 import com.mvp.olderya.service.CaregiverService;
 import io.swagger.v3.oas.annotations.Operation;
 import io.swagger.v3.oas.annotations.tags.Tag;
 import jakarta.validation.Valid;
 import lombok.RequiredArgsConstructor;
 import org.springframework.http.HttpStatus;
 import org.springframework.http.ResponseEntity;
 import org.springframework.web.bind.annotation.*;
 
 import java.util.List;
 
 @RestController
 @RequestMapping("/api/caregivers")
 @RequiredArgsConstructor
 @Tag(name = "Caregivers", description = "Endpoints for managing caregivers")
 public class CaregiverController {
 
     private final CaregiverService caregiverService;
 
     @PostMapping
     @Operation(summary = "Create a new caregiver", description = "Registers a new caregiver in the system.")
     @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
         @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Caregiver created successfully"),
         @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data")
     })
     public ResponseEntity<CaregiverResponse> create(@RequestBody @Valid CaregiverRequest request) {
         return new ResponseEntity<>(caregiverService.create(request), HttpStatus.CREATED);
     }
 
     @GetMapping
     @Operation(summary = "Get all caregivers", description = "Retrieves a list of all registered caregivers.")
     @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "List of caregivers retrieved successfully")
     public ResponseEntity<List<CaregiverResponse>> findAll() {
         return ResponseEntity.ok(caregiverService.findAll());
     }
 
     @GetMapping("/{id}")
     @Operation(summary = "Get caregiver by ID", description = "Retrieves specific caregiver details by their unique ID.")
     @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
         @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Caregiver found"),
         @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Caregiver not found")
     })
     public ResponseEntity<CaregiverResponse> findById(@PathVariable Long id) {
         return ResponseEntity.ok(caregiverService.findById(id));
     }
 }
