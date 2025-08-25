package com.example.dto.response_dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.UUID;


@Setter
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class RegisterCustomerResponseDTO {

    private RegisterResponseDTO response;

    private UUID customerId;

    private String phoneNumber;

    private String address;

    private LocalDate dateOfBirth;
}
