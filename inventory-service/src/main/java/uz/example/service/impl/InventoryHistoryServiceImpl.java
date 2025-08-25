package uz.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import uz.example.client.producer.ReportProducer;
import uz.example.entity.InventoryHistory;
import uz.example.enums.EventType;
import uz.example.repository.InventoryHistoryRepository;
import uz.example.service.InventoryHistoryService;

import java.time.LocalDateTime;
import java.util.UUID;


@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryHistoryServiceImpl implements InventoryHistoryService {

    private final InventoryHistoryRepository inventoryHistoryRepository;

    private final ReportProducer reportProducer;

    public void createAndSaveHistory(UUID productId, EventType eventType, Integer quantityChange, UUID sourceReferenceId) {

        InventoryHistory history = InventoryHistory.builder()
                .productId(productId)
                .eventType(eventType)
                .quantityChange(quantityChange)
                .orderId(sourceReferenceId)
                .timestamp(LocalDateTime.now())
                .build();

        InventoryHistory save = inventoryHistoryRepository.save(history);

        reportProducer.produceReport(save);

        log.info("Audited {} for product {} with change {}", eventType, productId, quantityChange);
    }
}
