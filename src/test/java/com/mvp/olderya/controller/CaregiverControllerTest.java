package com.mvp.olderya.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mvp.olderya.dto.request.CaregiverRequest;
import com.mvp.olderya.dto.response.CaregiverResponse;
import com.mvp.olderya.service.CaregiverService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser
class CaregiverControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CaregiverService caregiverService;

    @Autowired
    private ObjectMapper objectMapper;

    private CaregiverRequest request;
    private CaregiverResponse response;

    @BeforeEach
    void setUp() {
        request = new CaregiverRequest();
        request.setName("John Doe");
        request.setEmail("john@example.com");
        request.setPassword("password123");
        request.setSpecialization("Elderly Care");
        request.setHourlyRate(new BigDecimal("25.00"));

        response = new CaregiverResponse();
        response.setId(1L);
        response.setName(request.getName());
        response.setEmail(request.getEmail());
        response.setSpecialization(request.getSpecialization());
        response.setHourlyRate(request.getHourlyRate());
        response.setAvailable(true);
    }

    @Test
    void create_ShouldReturn201Created() throws Exception {
        when(caregiverService.create(any(CaregiverRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/caregivers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value(response.getName()))
                .andExpect(jsonPath("$.email").value(response.getEmail()));
    }

    @Test
    void findAll_ShouldReturnOk() throws Exception {
        when(caregiverService.findAll()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/caregivers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value(response.getName()));
    }

    @Test
    void findById_ShouldReturnOk_WhenFound() throws Exception {
        when(caregiverService.findById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/caregivers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(response.getName()));
    }
}
