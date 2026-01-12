package com.company.cutting_control.service;

import com.company.cutting_control.domain.MonthlySettlement;
import com.company.cutting_control.dto.YearlySummaryResponseDTO;
import com.company.cutting_control.exception.BusinessException;
import com.company.cutting_control.repository.MonthlySettlementRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class YearlySummaryService {

    private final MonthlySettlementRepository repository;

    public YearlySummaryService(MonthlySettlementRepository repository) {
        this.repository = repository;
    }

    public YearlySummaryResponseDTO getYearSummary(int year) {

        List<MonthlySettlement> months = repository.findByYear(year);

        if (months.isEmpty()) {
            throw new BusinessException("No monthly settlements found for this year");
        }

        int totalPieces = months.stream()
                .mapToInt(MonthlySettlement::getTotalPieces)
                .sum();

        BigDecimal totalAmount = months.stream()
                .map(MonthlySettlement::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        double avgPieces = totalPieces / 12.0;
        BigDecimal avgAmount = totalAmount.divide(BigDecimal.valueOf(12), 2, BigDecimal.ROUND_HALF_UP);

        return new YearlySummaryResponseDTO(
                year,
                totalPieces,
                totalAmount,
                avgPieces,
                avgAmount
        );
    }
}
