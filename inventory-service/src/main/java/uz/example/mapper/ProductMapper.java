package uz.example.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;
import uz.example.dto.request_dto.ProductRequestDTO;
import uz.example.dto.response_dto.ProductResponseDTO;
import uz.example.entity.AttributeKey;
import uz.example.entity.Product;


@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mappings({
            @Mapping(source = "key", target = "key"),
            @Mapping(source = "attributeValue.value", target = "value")
    })
    ProductResponseDTO.AttributeResponseDTO toOrderAttributeResponseDTO(AttributeKey attributeKey);


    @Mappings({
            @Mapping(source = "key", target = "key"),
            @Mapping(source = "value", target = "attributeValue.value")
    })
    AttributeKey toOrderAttributeRequestDTO(ProductRequestDTO.AttributeRequestDTO attributeRequestDTO);


    @Named("toProductResponse")
    @Mappings({
            @Mapping(source = "id", target = "productId"),
            @Mapping(source = "productName", target = "productName"),
            @Mapping(source = "supplier.username", target = "productOwner"),
            @Mapping(source = "productQuantity", target = "onStock"),
            @Mapping(source = "productPrice", target = "productPrice"),
            @Mapping(source = "category.categoryName", target = "categoryName"),
            @Mapping(source = "category.keys", target = "attributes")
    })
    ProductResponseDTO toProductResponse(Product product);

    @Named("toProduct")
    @Mappings({
            @Mapping(source = "productName", target = "productName"),
            @Mapping(source = "inStock", target = "productQuantity"),
            @Mapping(source = "price", target = "productPrice"),
            @Mapping(source = "categoryName", target = "category.categoryName"),
            @Mapping(source = "attributes", target = "category.keys")
    })
    Product toProduct(ProductRequestDTO productRequestDTO);
}
