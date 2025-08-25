package uz.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.example.entity.ProductReport;

import java.util.UUID;

public interface ProductReportRepository extends JpaRepository<ProductReport, UUID> {
}
