package com.example.service;

import com.example.dto.request_dto.RegisterCustomerRequestDTO;
import com.example.dto.request_dto.UpdateCustomerProfileRequestDTO;
import com.example.dto.response_dto.RegisterCustomerResponseDTO;
import com.example.dto.response_dto.UpdateCustomerProfileResponseDTO;
import com.example.dto.response_dto.UserResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public interface CustomerService {
    RegisterCustomerResponseDTO create(RegisterCustomerRequestDTO registerCustomerRequestDTO);

    UpdateCustomerProfileResponseDTO updateCustomerProfile(UpdateCustomerProfileRequestDTO updateUserProfileRequestDTO, Authentication authentication);

    void removeCustomer(UUID customerId, HttpServletRequest request);
}
