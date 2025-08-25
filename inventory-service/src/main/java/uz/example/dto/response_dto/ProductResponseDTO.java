package uz.example.dto.response_dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDTO {

    private UUID productId;

    private String productName;

    private BigDecimal productPrice;

    private String productOwner;

    private Integer onStock;

    private String categoryName;

    private List<AttributeResponseDTO> attributes;

    @Setter
    @Getter
    @ToString
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AttributeResponseDTO {
        private String key;
        private String value;
    }

}
