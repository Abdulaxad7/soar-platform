package uz.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.example.entity.Supplier;

import java.util.Optional;
import java.util.UUID;

public interface SupplierRepository extends JpaRepository<Supplier, UUID> {
    Optional<Supplier> findByUsername(String username);
}