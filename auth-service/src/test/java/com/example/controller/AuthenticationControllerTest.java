package com.example.controller;

import com.example.dto.request_dto.RegisterRequestDTO;
import com.example.dto.response_dto.AuthenticationResponseDTO;
import com.example.dto.response_dto.RegisterResponseDTO;
import com.example.dto.response_dto.TokenDTO;
import com.example.service.AuthenticationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.UUID;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthenticationControllerTest {

    @Mock
    private AuthenticationService authenticationService;

    @InjectMocks
    private AuthenticationController authenticationController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(authenticationController).build();
    }

    @Test
    void authenticateTest() throws Exception {
        AuthenticationResponseDTO responseDTO = new AuthenticationResponseDTO(new TokenDTO("access-token", "refresh-token"));

        when(authenticationService.authenticate(any())).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/auth/authenticate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"user123\", \"password\":\"password123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token.accessToken").value("access-token"))
                .andExpect(jsonPath("$.token.refreshToken").value("refresh-token"));

        verify(authenticationService, times(1)).authenticate(any());
    }

    @Test
    void registerUserTest() throws Exception {
        RegisterRequestDTO requestDTO =  RegisterRequestDTO.builder()
                .email("john.doe@example.com")
                .firstName("John")
                .lastName("Doee")
                .build();
        RegisterResponseDTO responseDTO = new RegisterResponseDTO(UUID.randomUUID(), "john.doe", "password123", "John", "Doee", "john.doe@example.com");

        when(authenticationService.register(requestDTO)).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"John\", \"lastName\":\"Doee\", \"email\":\"john.doe@example.com\", \"password\":\"password123\"}"))
                .andExpect(status().isCreated());

        verify(authenticationService, times(1)).register(any());
    }

    @Test
    void logoutUserTest() throws Exception {
        doNothing().when(authenticationService).logoutUser(any());

        mockMvc.perform(post("/api/v1/auth/log-out"))
                .andExpect(status().isNoContent());

        verify(authenticationService, times(1)).logoutUser(any());
    }

    @Test
    void refreshTokenTest() throws Exception {
        AuthenticationResponseDTO responseDTO = new AuthenticationResponseDTO(new TokenDTO("new-access-token", "new-refresh-token"));

        when(authenticationService.refreshToken(any())).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/auth/refresh-token")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token.accessToken").value("new-access-token"))
                .andExpect(jsonPath("$.token.refreshToken").value("new-refresh-token"));

        verify(authenticationService, times(1)).refreshToken(any());
    }
}
