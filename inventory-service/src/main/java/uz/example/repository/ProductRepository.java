package uz.example.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import uz.example.entity.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    @EntityGraph(attributePaths = "category")
    Optional<Product> findProductByIdAndSupplier_Username(UUID productId, String username);

    @Query(value = """
            select
                p.id,
                p.product_name,
                p.product_price,
                p.product_quantity,
                p.supplier_id,
                p.category_id,
                c.id as category_id_alias,
                c.category_name
            from products p
            join suppliers s on s.id = p.supplier_id
            join categories c on c.id = p.category_id
            where s.username = :username
            """, nativeQuery = true)
    List<Product> findAllBySupplier_Username(String username);

    void deleteProductByIdAndSupplier_Username(UUID productId, String username);
}
