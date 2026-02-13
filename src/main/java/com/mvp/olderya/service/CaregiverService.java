package com.mvp.olderya.service;
 
 import com.mvp.olderya.domain.Caregiver;
 import com.mvp.olderya.dto.request.CaregiverRequest;
 import com.mvp.olderya.dto.response.CaregiverResponse;
 import com.mvp.olderya.repository.CaregiverRepository;
 import lombok.RequiredArgsConstructor;
 import org.springframework.security.crypto.password.PasswordEncoder;
 import org.springframework.stereotype.Service;
 import org.springframework.transaction.annotation.Transactional;
 
 import java.util.List;
 import java.util.stream.Collectors;
 
 @Service
 @RequiredArgsConstructor
 public class CaregiverService {
 
     private final CaregiverRepository caregiverRepository;
     private final PasswordEncoder passwordEncoder;
 
     @Transactional
     public CaregiverResponse create(CaregiverRequest request) {
         if (caregiverRepository.findByEmail(request.getEmail()).isPresent()) {
             throw new RuntimeException("Email already in use");
         }
 
         Caregiver caregiver = new Caregiver();
         caregiver.setName(request.getName());
         caregiver.setEmail(request.getEmail());
         caregiver.setPassword(passwordEncoder.encode(request.getPassword()));
         caregiver.setSpecialization(request.getSpecialization());
         caregiver.setHourlyRate(request.getHourlyRate());
         caregiver.setAvailable(true);
 
         Caregiver savedCaregiver = caregiverRepository.save(caregiver);
         return mapToResponse(savedCaregiver);
     }
 
     public List<CaregiverResponse> findAll() {
         return caregiverRepository.findAll().stream()
                 .map(this::mapToResponse)
                 .collect(Collectors.toList());
     }
 
     public CaregiverResponse findById(Long id) {
         Caregiver caregiver = caregiverRepository.findById(id)
                 .orElseThrow(() -> new RuntimeException("Caregiver not found"));
         return mapToResponse(caregiver);
     }
 
     private CaregiverResponse mapToResponse(Caregiver caregiver) {
         CaregiverResponse response = new CaregiverResponse();
         response.setId(caregiver.getId());
         response.setName(caregiver.getName());
         response.setEmail(caregiver.getEmail());
         response.setSpecialization(caregiver.getSpecialization());
         response.setHourlyRate(caregiver.getHourlyRate());
         response.setAvailable(caregiver.isAvailable());
         return response;
     }
 }
