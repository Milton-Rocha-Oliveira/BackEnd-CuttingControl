package com.company.cutting_control.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.company.cutting_control.domain.MonthlySettlement;
import com.company.cutting_control.domain.Settlement;
import com.company.cutting_control.exception.BusinessException;
import com.company.cutting_control.repository.MonthlySettlementRepository;
import com.company.cutting_control.repository.SettlementRepository;

import jakarta.transaction.Transactional;

@Service
public class MonthlySettlementService {

    private final SettlementRepository settlementRepository;
    private final MonthlySettlementRepository monthlySettlementRepository;

    public MonthlySettlementService(
            SettlementRepository settlementRepository,
            MonthlySettlementRepository monthlySettlementRepository
    ) {
        this.settlementRepository = settlementRepository;
        this.monthlySettlementRepository = monthlySettlementRepository;
    }

    @Transactional
    public MonthlySettlement closeMonth(int year, int month) {

        if (monthlySettlementRepository.existsByYearAndMonth(year, month)) {
            throw new BusinessException("Monthly settlement already exists for this period");
        }

        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        List<Settlement> settlements =
                settlementRepository.findBySettlementDateBetween(startDate, endDate);

        if (settlements.isEmpty()) {
            throw new BusinessException("No settlements found for the selected month");
        }

        int totalPieces = settlements.stream()
                .mapToInt(Settlement::getTotalPieces)
                .sum();

        BigDecimal totalAmount = settlements.stream()
                .map(Settlement::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        MonthlySettlement monthlySettlement =
                new MonthlySettlement(year, month, totalPieces, totalAmount);

        return monthlySettlementRepository.save(monthlySettlement);
    }
}
