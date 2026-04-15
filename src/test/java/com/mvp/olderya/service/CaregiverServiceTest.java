package com.mvp.olderya.service;

import com.mvp.olderya.domain.Caregiver;
import com.mvp.olderya.dto.request.CaregiverRequest;
import com.mvp.olderya.dto.response.CaregiverResponse;
import com.mvp.olderya.repository.CaregiverRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CaregiverServiceTest {

    @Mock
    private CaregiverRepository caregiverRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private CaregiverService caregiverService;

    private CaregiverRequest request;
    private Caregiver caregiver;

    @BeforeEach
    void setUp() {
        request = new CaregiverRequest();
        request.setName("John Doe");
        request.setEmail("john@example.com");
        request.setPassword("password123");
        request.setSpecialization("Elderly Care");
        request.setHourlyRate(new BigDecimal("25.00"));

        caregiver = new Caregiver();
        caregiver.setId(1L);
        caregiver.setName(request.getName());
        caregiver.setEmail(request.getEmail());
        caregiver.setSpecialization(request.getSpecialization());
        caregiver.setHourlyRate(request.getHourlyRate());
        caregiver.setAvailable(true);
    }

    @Test
    void create_ShouldReturnCaregiverResponse_WhenSuccessful() {
        when(caregiverRepository.findByEmail(request.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(request.getPassword())).thenReturn("encodedPassword");
        when(caregiverRepository.save(any(Caregiver.class))).thenReturn(caregiver);

        CaregiverResponse response = caregiverService.create(request);

        assertNotNull(response);
        assertEquals(caregiver.getName(), response.getName());
        assertEquals(caregiver.getEmail(), response.getEmail());
        verify(caregiverRepository).save(any(Caregiver.class));
    }

    @Test
    void create_ShouldThrowException_WhenEmailAlreadyExists() {
        when(caregiverRepository.findByEmail(request.getEmail())).thenReturn(Optional.of(caregiver));

        assertThrows(RuntimeException.class, () -> caregiverService.create(request));
        verify(caregiverRepository, never()).save(any(Caregiver.class));
    }

    @Test
    void findById_ShouldReturnCaregiverResponse_WhenFound() {
        when(caregiverRepository.findById(1L)).thenReturn(Optional.of(caregiver));

        CaregiverResponse response = caregiverService.findById(1L);

        assertNotNull(response);
        assertEquals(caregiver.getId(), response.getId());
    }

    @Test
    void findById_ShouldThrowException_WhenNotFound() {
        when(caregiverRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> caregiverService.findById(1L));
    }
}
