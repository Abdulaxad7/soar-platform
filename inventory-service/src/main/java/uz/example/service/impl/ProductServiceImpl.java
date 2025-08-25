package uz.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import uz.example.client.event.OrderEvent;
import uz.example.client.event.ProductEvent;
import uz.example.client.producer.InventorySagaProducer;
import uz.example.dto.request_dto.ProductRequestDTO;
import uz.example.dto.response_dto.ProductResponseDTO;
import uz.example.entity.Category;
import uz.example.entity.Product;
import uz.example.entity.Supplier;
import uz.example.enums.EventType;
import uz.example.handler.exeptions.InsufficientProducts;
import uz.example.handler.exeptions.ProductNotFoundException;
import uz.example.mapper.ProductMapper;
import uz.example.repository.ProductRepository;
import uz.example.service.CategoryService;
import uz.example.service.InventoryHistoryService;
import uz.example.service.ProductService;
import uz.example.service.SupplierService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;
    private final InventorySagaProducer producer;
    private final SupplierService supplierService;
    private final CategoryService categoryService;
    private final ProductRepository productRepository;
    private final InventoryHistoryService inventoryHistoryService;

    @Override
    @Transactional(rollbackFor = InsufficientProducts.class)
    public void reserveStock(OrderEvent event) {

//        if (!event.getProducts().isEmpty()) {
//            throw new RuntimeException("Some custom exception");
//        }

        Set<UUID> ids = event.getProducts().stream()
                .map(ProductEvent::getProductId)
                .collect(Collectors.toSet());

        List<Product> productsInDb = productRepository.findAllById(ids);

        if (productsInDb.size() != ids.size()) {
            producer.insufficientProducts(event, ids.toArray(UUID[]::new));
            log.error("One or more products in the order could not be found.");
            return;
        }

        Map<UUID, Integer> requiredQuantities = event.getProducts().stream()
                .collect(Collectors.toMap(ProductEvent::getProductId, ProductEvent::getCount));

        Map<UUID, Product> productsMap = productsInDb.stream()
                .collect(Collectors.toMap(Product::getId, product -> product));

        List<Product> updatedProducts = new ArrayList<>();

        for (Map.Entry<UUID, Integer> required : requiredQuantities.entrySet()) {
            UUID productId = required.getKey();
            Integer requiredAmount = required.getValue();
            Product product = productsMap.get(productId);

            if (product == null) {
                log.error("Product not found in fetched list: " + productId);
                return;
            }

            if (product.getProductQuantity() < requiredAmount) {
                producer.insufficientProducts(event, productId);
                log.error("There are not enough products with id: {}. Required: {}, Available: {}",
                        productId.toString(), requiredAmount, product.getProductQuantity());
                return;
            }

            int newQuantity = product.getProductQuantity() - requiredAmount;
            product.setProductQuantity(newQuantity);
            updatedProducts.add(product);

            inventoryHistoryService.createAndSaveHistory(productId, EventType.RESERVED, -requiredAmount, event.getOrderId());
        }

        productRepository.saveAll(updatedProducts);
        producer.requestConfirmed(event, ids.toArray(UUID[]::new));
    }

    @Override
    public Boolean validateProducts(List<UUID> ids) {
        for (UUID id : ids) {
            if (productRepository.existsById(id)) {
                return false;
            }
        }
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts(Authentication authentication) {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        List<Product> products = productRepository.findAllBySupplier_Username(userDetails.getUsername());
        return products.stream().map(productMapper::toProductResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDTO getProduct(UUID productId, Authentication authentication) {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        Optional<Product> optional = productRepository.findProductByIdAndSupplier_Username(productId, userDetails.getUsername());

        if (optional.isPresent()) {
            return productMapper.toProductResponse(optional.get());
        }
        throw new ProductNotFoundException("Product not found");
    }

    @Override
    @Transactional(propagation = Propagation.NESTED)
    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO, Authentication connectedUser) {

        UserDetails userDetails = (UserDetails) connectedUser.getPrincipal();

        Product product = productMapper.toProduct(productRequestDTO);

        Category persist = categoryService.persist(productRequestDTO);

        product.setCategory(persist);

        Supplier supplierByUsername = supplierService.findSupplierByUsername(userDetails.getUsername());

        product.setSupplier(supplierByUsername);

        Product savedProduct = productRepository.save(product);

        inventoryHistoryService.createAndSaveHistory(savedProduct.getId(), EventType.ADDED, savedProduct.getProductQuantity(), null);
        return productMapper.toProductResponse(savedProduct);
    }

    @Override
    @Transactional
    public void removeProductFromStock(UUID productId, Authentication connectedUser) {
        UserDetails userDetails = (UserDetails) connectedUser.getPrincipal();
        Optional<Product> optional = productRepository.findProductByIdAndSupplier_Username(productId, userDetails.getUsername());

        if (optional.isPresent()) {
            Product product = optional.get();
            productRepository.delete(product);

            inventoryHistoryService.createAndSaveHistory(product.getId(), EventType.REMOVED, -product.getProductQuantity(), null);

        } else {
            throw new ProductNotFoundException("Product not found");
        }
    }

    @Override
    @Transactional
    public ProductResponseDTO updateInStock(UUID productId, Integer change, EventType eventType, Authentication connectedUser) {
        UserDetails userDetails = (UserDetails) connectedUser.getPrincipal();
        Optional<Product> optional = productRepository.findProductByIdAndSupplier_Username(productId, userDetails.getUsername());

        if (optional.isPresent()) {
            Product product = optional.get();
            int newValue = eventType.equals(EventType.ADDED) ?
                    product.getProductQuantity() + change : product.getProductQuantity() - change;

            product.setProductQuantity(Math.max(newValue, 0));

            Integer quantityChange = eventType.equals(EventType.ADDED) ? change : -change;

            inventoryHistoryService.createAndSaveHistory(productId, eventType, quantityChange, null);

            return productMapper.toProductResponse(product);
        }
        throw new ProductNotFoundException("Product not found");
    }

}
