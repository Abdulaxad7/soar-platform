package com.example.service.impl;

import com.example.dto.request_dto.AuthenticationRequestDTO;
import com.example.dto.request_dto.RegisterCustomerRequestDTO;
import com.example.dto.request_dto.RegisterRequestDTO;
import com.example.dto.response_dto.AuthenticationResponseDTO;
import com.example.dto.response_dto.RegisterCustomerResponseDTO;
import com.example.dto.response_dto.RegisterResponseDTO;
import com.example.dto.response_dto.TokenDTO;
import com.example.enums.Role;
import com.example.handlers.exceptions.InvalidTokenTypeException;
import com.example.handlers.exceptions.UserHasAccountException;
import com.example.handlers.exceptions.UserNotFoundException;
import com.example.service.AuthenticationService;
import com.example.service.CustomerService;
import com.example.service.JwtService;
import com.example.service.UserDetailsService;
import com.example.service.UserService;
import com.example.util.PasswordGenerator;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final JwtService jwtService;

    private final UserService userService;

    private final PasswordGenerator passwordGenerator;

    private final UserDetailsService userDetailsService;

    @Override
    public AuthenticationResponseDTO authenticate(AuthenticationRequestDTO authenticationRequestDTO) {

        var user = userService.findUserByUsername(authenticationRequestDTO.getUsername());

        if (user.isPresent() && passwordGenerator.matches(authenticationRequestDTO.getPassword(), user.get().getPassword())) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(user.get().getUsername());

            var token = generateToken(userDetails);

            return AuthenticationResponseDTO.builder()
                    .token(token)
                    .build();
        }
        throw new UserNotFoundException("Incorrect username or password");
    }

    @Override
    @Transactional
    public RegisterResponseDTO register(RegisterRequestDTO registerRequestDTO) {

        if (!userService.existsUserByEmail(registerRequestDTO.getEmail())) {
            var plainPassword = passwordGenerator.generatePassword();
            var password = passwordGenerator.encode(plainPassword);

            registerRequestDTO.setPassword(password);
            registerRequestDTO.setRole(Role.READ_ONLY.name());

            RegisterResponseDTO user = userService.createUser(registerRequestDTO);

            user.setPassword(plainPassword);
            return user;
        }

        throw new UserHasAccountException("Oppps, you are in the wrong place, request to authenticate");
    }

    @Override
    public void logoutUser(HttpServletRequest request) {
        jwtService.removeToken(request);
    }

    @Override
    public AuthenticationResponseDTO refreshToken(HttpServletRequest request) {
        final String authHeader = request.getHeader("Authorization");
        final String refreshToken;

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new InvalidTokenTypeException("Missing or invalid Authorization header");
        }

        refreshToken = authHeader.substring(7);

        if (!jwtService.isTokenNotExpired(refreshToken)) {
            throw new InvalidTokenTypeException("Refresh token is expired");
        }

        String username = jwtService.extractUsername(refreshToken);
        UserDetails user = userDetailsService.loadUserByUsername(username);

        if (!jwtService.validateRefreshToken(refreshToken, user)) {
            throw new InvalidTokenTypeException("Refresh token is not valid");
        }

        String accessToken = jwtService.generateAccessToken(user);
        return AuthenticationResponseDTO.builder()
                .token(TokenDTO.builder()
                        .accessToken(accessToken)
                        .refreshToken(refreshToken)
                        .build()).build();
    }


    @Override
    public boolean existsUserByEmail(String email) {
        return userService.existsUserByEmail(email);
    }

    @Override
    public String generatePassword() {
        return passwordGenerator.generatePassword();
    }

    @Override
    public String encode(String plainPassword) {
        return passwordGenerator.encode(plainPassword);
    }

    @Override
    public void removeToken(HttpServletRequest request) {
        jwtService.removeToken(request);
    }

    private TokenDTO generateToken(UserDetails userDetails) {
        return TokenDTO.builder()
                .accessToken(jwtService.generateAccessToken(userDetails))
                .refreshToken(jwtService.generateRefreshToken(userDetails))
                .build();
    }
}