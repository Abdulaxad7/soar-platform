package uz.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.example.dto.UserEventDTO;
import uz.example.entity.AuthReport;
import uz.example.mapper.AuthReportMapper;
import uz.example.repository.AuthReportRepository;
import uz.example.service.AuthReportService;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthReportServiceImpl implements AuthReportService {

    private final AuthReportRepository authReportRepository;
    private final AuthReportMapper authReportMapper;

    @Override
    @Transactional
    public void authReport(UserEventDTO userEventDTO) {
        log.info("Handling save authentication report...");
        log.info(userEventDTO.toString());
        AuthReport authReport = authReportMapper.toAuthReport(userEventDTO);

        authReportRepository.save(authReport);
    }
}
