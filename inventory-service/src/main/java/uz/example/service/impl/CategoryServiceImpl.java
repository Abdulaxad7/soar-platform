package uz.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.example.dto.request_dto.ProductRequestDTO;
import uz.example.entity.AttributeKey;
import uz.example.entity.AttributeValue;
import uz.example.entity.Category;
import uz.example.repository.CategoryRepository;
import uz.example.service.CategoryService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    @Override
    @Transactional
    public Category persist(ProductRequestDTO productRequestDTO) {
        String categoryName = productRequestDTO.getCategoryName();
        Optional<Category> existingCategory = categoryRepository.findByCategoryName(categoryName);

        if (existingCategory.isPresent()) {
            return existingCategory.get();
        } else {

            Category newCategory = Category.builder()
                    .categoryName(categoryName)
                    .build();

            List<AttributeKey> attributeKeys = new ArrayList<>();
            for (ProductRequestDTO.AttributeRequestDTO attributeDTO : productRequestDTO.getAttributes()) {
                AttributeValue newAttributeValue = AttributeValue.builder()
                        .value(attributeDTO.getValue())
                        .build();

                AttributeKey newAttributeKey = AttributeKey.builder()
                        .key(attributeDTO.getKey())
                        .attributeValue(newAttributeValue)
                        .build();
                attributeKeys.add(newAttributeKey);
            }
            newCategory.setKeys(attributeKeys);

            return categoryRepository.save(newCategory);
        }
    }
}