package com.example.client.event;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class OrderReportEvent implements Serializable {

    @JsonProperty(value = "id")
    private UUID orderId;

    private String username;

    private String location;

    @JsonProperty(value = "payment_method")
    private String paymentMethod;

    @JsonProperty(value = "order_date")
    private String orderDate;

    @JsonProperty(value = "status")
    private String orderStatus;

}
