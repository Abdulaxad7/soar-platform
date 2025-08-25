package uz.example.service;

import uz.example.enums.EventType;

import java.util.UUID;

public interface InventoryHistoryService {
    void createAndSaveHistory(UUID productId, EventType eventType, Integer quantityChange, UUID orderId);
}
