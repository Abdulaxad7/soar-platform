package uz.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.example.entity.Category;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    Optional<Category> findByCategoryName(String categoryName);
}