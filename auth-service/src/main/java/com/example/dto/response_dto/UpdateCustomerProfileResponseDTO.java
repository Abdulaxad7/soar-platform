package com.example.dto.response_dto;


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
public class UpdateCustomerProfileResponseDTO {

    private UserResponseDTO user;

    private String phoneNumber;

    private String address;

    private LocalDate dateOfBirth;

}
