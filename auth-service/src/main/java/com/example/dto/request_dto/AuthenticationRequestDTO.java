package com.example.dto.request_dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationRequestDTO implements Serializable {

    @NotBlank(message = "Username is required")
    @Size(min = 7, message = "Username has to be at least 7 characters")
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 10, message = "Password has to be at least 10 characters")
    private String password;

}
