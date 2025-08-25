package com.example.dto.request_dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterCustomerRequestDTO {

    private @Valid RegisterRequestDTO user;

    @NotBlank(message = "Phone number is required")
    @Size(min = 12, max = 15, message = "Phone number has to between 12-15 characters")
    private String phoneNumber;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Oppps, you haven't been born yet")
    private LocalDate dateOfBirth;
}
