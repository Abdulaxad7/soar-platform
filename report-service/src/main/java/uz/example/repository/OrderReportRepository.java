package uz.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.example.entity.OrderReport;

import java.util.UUID;

public interface OrderReportRepository extends JpaRepository<OrderReport, UUID> {
}
