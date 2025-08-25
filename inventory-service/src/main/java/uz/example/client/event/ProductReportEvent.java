package uz.example.client.event;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ProductReportEvent implements Serializable {

    private UUID eventId;

    private UUID productId;

    private UUID orderId;

    private String eventType;

    private Integer quantityChange;

    private LocalDateTime timestamp;
}
