package uz.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.example.entity.InventoryHistory;

import java.util.UUID;

public interface InventoryHistoryRepository extends JpaRepository<InventoryHistory, UUID> {
}
