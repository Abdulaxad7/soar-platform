package com.example.service;

import com.example.dto.request_dto.RegisterRequestDTO;
import com.example.dto.response_dto.RegisterResponseDTO;
import com.example.dto.response_dto.UserResponseDTO;
import com.example.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.security.core.Authentication;

import java.util.Optional;

public interface UserService {

    RegisterResponseDTO createUser(RegisterRequestDTO registerRequestDTO);

    Optional<User> findUserByUsername(String username);

    UserResponseDTO getUserProfile(Authentication authentication);

    boolean existsUserByEmail(@NotBlank(message = "Email is required") @Size(min = 10, message = "Email has to be at least 10 characters") String email);

    void updateUserProfile(String firstName, String lastName, String username);
}
