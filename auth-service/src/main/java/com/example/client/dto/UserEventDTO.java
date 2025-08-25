package com.example.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.UUID;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserEventDTO implements Serializable {
    private UUID id;

    private String address;

    @JsonProperty(value = "date_of_birth")
    private String dateOfBirth;

    @JsonProperty(value = "phone_number")
    private String phoneNumber;

    @JsonProperty(value = "user_id")
    private String userId;

    @JsonProperty(value = "event_type")
    private String eventType;
}
