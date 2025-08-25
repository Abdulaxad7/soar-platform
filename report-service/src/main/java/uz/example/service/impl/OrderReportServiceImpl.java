package uz.example.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.example.dto.OrderReportEvent;
import uz.example.entity.OrderReport;
import uz.example.mapper.OrderReportMapper;
import uz.example.repository.OrderReportRepository;
import uz.example.service.OrderReportService;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderReportServiceImpl implements OrderReportService {

    private final OrderReportRepository orderReportRepository;
        private final OrderReportMapper orderReportMapper;

    @Override
    @Transactional
    public void orderReport(OrderReportEvent orderReportEvent) {
        log.info("Handling order event...");

        OrderReport orderReport = orderReportMapper.toOrderReport(orderReportEvent);

        orderReportRepository.save(orderReport);
    }
}
