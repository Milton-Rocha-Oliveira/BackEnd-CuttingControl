package com.company.cutting_control.scheduler;

import java.time.LocalDate;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.company.cutting_control.exception.BusinessException;
import com.company.cutting_control.service.MonthlySettlementService;

@Component
public class MonthlySettlementScheduler {

    private final MonthlySettlementService monthlySettlementService;

    public MonthlySettlementScheduler(MonthlySettlementService monthlySettlementService) {
        this.monthlySettlementService = monthlySettlementService;
    }

    /**
     * Executa automaticamente no último dia de cada mês às 23:59
     */
    @Scheduled(cron = "0 59 23 L * ?")
    public void autoCloseMonth() {

        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();

        try {
            monthlySettlementService.closeMonth(year, month);
        } catch (BusinessException ex) {
            // Mês já fechado ou sem settlements
            // Comportamento esperado → não faz nada
        }
    }
}
