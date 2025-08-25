package com.example.service;

import com.example.dto.request_dto.AuthenticationRequestDTO;
import com.example.dto.request_dto.RegisterCustomerRequestDTO;
import com.example.dto.request_dto.RegisterRequestDTO;
import com.example.dto.response_dto.AuthenticationResponseDTO;
import com.example.dto.response_dto.RegisterCustomerResponseDTO;
import com.example.dto.response_dto.RegisterResponseDTO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.UUID;

public interface AuthenticationService {
    AuthenticationResponseDTO authenticate(AuthenticationRequestDTO authenticationRequestDTO);

    RegisterResponseDTO register(RegisterRequestDTO registerRequestDTO);

    void logoutUser(HttpServletRequest request);

    AuthenticationResponseDTO refreshToken(HttpServletRequest request);

    boolean existsUserByEmail(String email);

    String generatePassword();

    String encode(String plainPassword);

    void removeToken(HttpServletRequest request);
}
