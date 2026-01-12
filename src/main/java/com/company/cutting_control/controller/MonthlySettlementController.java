package com.company.cutting_control.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.company.cutting_control.domain.MonthlySettlement;
import com.company.cutting_control.service.MonthlySettlementService;

@RestController
@RequestMapping("/api/monthly-settlements")
public class MonthlySettlementController {

    private final MonthlySettlementService monthlySettlementService;

    public MonthlySettlementController(MonthlySettlementService monthlySettlementService) {
        this.monthlySettlementService = monthlySettlementService;
    }

    @PostMapping
    public ResponseEntity<MonthlySettlement> closeMonth(
            @RequestParam int year,
            @RequestParam int month
    ) {
        MonthlySettlement result =
                monthlySettlementService.closeMonth(year, month);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result);
    }
}
