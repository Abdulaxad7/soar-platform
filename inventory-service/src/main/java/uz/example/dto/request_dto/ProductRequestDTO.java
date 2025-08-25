package uz.example.dto.request_dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigInteger;
import java.util.List;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDTO {


    @NotBlank(message = "Product name is required")
    private String productName;

    @NotNull(message = "In stock is required")
    @Min(value = 1, message = "In stock must be at least 1")
    private Integer inStock;

    @NotNull(message = "Price is required")
    @Min(value = 1000, message = "Price must be at least 1000")
    private BigInteger price;


    @NotBlank(message = "Category name is required")
    private String categoryName;

    @NotEmpty(message = "Attributes are required")
    private List<AttributeRequestDTO> attributes;

    @Setter
    @Getter
    @ToString
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AttributeRequestDTO {
        private String key;
        private String value;
    }

}
