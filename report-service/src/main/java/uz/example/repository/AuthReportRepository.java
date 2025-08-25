package uz.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.example.entity.AuthReport;

import java.util.UUID;

public interface AuthReportRepository extends JpaRepository<AuthReport, UUID> {
}
