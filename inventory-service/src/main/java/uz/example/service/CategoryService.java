package uz.example.service;

import org.springframework.transaction.annotation.Transactional;
import uz.example.dto.request_dto.ProductRequestDTO;
import uz.example.entity.Category;

public interface CategoryService {
    @Transactional
    Category persist(ProductRequestDTO productRequestDTO);
}
