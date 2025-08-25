package com.example.dto.request_dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDTO implements Serializable {

    @NotBlank(message = "FirstName is required")
    @Size(min = 4, message = "Firstname has to be at least 5 characters")
    private String firstName;

    @NotBlank(message = "LastName is required")
    @Size(min = 4, message = "Lastname has to be at least 5 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Size(min = 10, message = "Email has to be at least 10 characters")
    private String email;

    @Null
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private transient String role;

    @Null
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String password;

}
