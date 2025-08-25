package uz.example.service;

import org.springframework.security.core.Authentication;
import uz.example.client.event.OrderEvent;
import uz.example.dto.request_dto.ProductRequestDTO;
import uz.example.dto.response_dto.ProductResponseDTO;
import uz.example.enums.EventType;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    void reserveStock(OrderEvent event);

    List<ProductResponseDTO> getAllProducts(Authentication authentication);

    ProductResponseDTO getProduct(UUID productId, Authentication authentication);

    ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO, Authentication connectedUser);

    void removeProductFromStock(UUID productId, Authentication connectedUser);


    ProductResponseDTO updateInStock(UUID productId, Integer change, EventType eventType, Authentication connectedUser);

    Boolean validateProducts(List<UUID> ids);
}
