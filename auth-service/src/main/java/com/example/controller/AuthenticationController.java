package com.example.controller;


import com.example.dto.request_dto.AuthenticationRequestDTO;
import com.example.dto.request_dto.RegisterRequestDTO;
import com.example.dto.response_dto.AuthenticationResponseDTO;
import com.example.dto.response_dto.RegisterResponseDTO;
import com.example.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication", description = "Endpoints for user authentication and registration")
public class AuthenticationController {

    private final AuthenticationService authenticationService;


    @Operation(summary = "Authenticate a user")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Authentication successful"),
            @ApiResponse(responseCode = "401", description = "Unauthorized - invalid credentials", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)})
    @PreAuthorize("isAnonymous()")
    @PostMapping(value = "/authenticate", consumes = "application/json", produces = "application/json")
    public ResponseEntity<AuthenticationResponseDTO> authenticate(@Valid @RequestBody AuthenticationRequestDTO authenticationRequestDTO) {
        return ResponseEntity.ok(authenticationService.authenticate(authenticationRequestDTO));
    }


    @Operation(summary = "Register a new user")
    @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "User registered successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RegisterResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content)})
    @PostMapping(value = "/register", consumes = "application/json", produces = "application/json")
    @PreAuthorize("hasAuthority('CREATE') or isAnonymous()")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<RegisterResponseDTO> registerUser(@Valid @RequestBody RegisterRequestDTO registerRequestDTO) {
        return ResponseEntity.status(201).body(authenticationService.register(registerRequestDTO));
    }

    @Operation(summary = "Logout user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "User logged out successfully")
    })
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/log-out")
    public ResponseEntity<Void> logoutUser(HttpServletRequest request) {
        authenticationService.logoutUser(request);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Refresh access token using a valid refresh token")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Access token refreshed successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = AuthenticationResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid or missing refresh token",
                    content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized or expired refresh token",
                    content = @Content),
            @ApiResponse(responseCode = "403", description = "Refresh token is not valid",
                    content = @Content)
    })
    @PreAuthorize("isAuthenticated()")
    @PostMapping(value = "/refresh-token", produces = "application/json")
    public ResponseEntity<AuthenticationResponseDTO> refreshToken(HttpServletRequest request) {
        return ResponseEntity.ok(authenticationService.refreshToken(request));
    }
}
