package uz.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import uz.example.dto.ProductReportEvent;
import uz.example.entity.ProductReport;
import uz.example.mapper.ProductReportMapper;
import uz.example.repository.ProductReportRepository;
import uz.example.service.ProductReportService;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductReportServiceImpl implements ProductReportService {

    private final ProductReportRepository productReportRepository;
    private final ProductReportMapper productReportMapper;
    @Override
    public void reportProduct(ProductReportEvent productReportEvent) {
        log.info("Handling product report...");

       ProductReport productReport = productReportMapper.toProductReport(productReportEvent);

        productReportRepository.save(productReport);
    }
}
