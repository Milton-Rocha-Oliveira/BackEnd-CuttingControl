package com.company.cutting_control.controller;

import com.company.cutting_control.dto.YearlySummaryResponseDTO;
import com.company.cutting_control.service.YearlySummaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class YearlySummaryController {

    private final YearlySummaryService service;

    public YearlySummaryController(YearlySummaryService service) {
        this.service = service;
    }

    @GetMapping("/yearly")
    public ResponseEntity<YearlySummaryResponseDTO> getYearSummary(
            @RequestParam int year
    ) {
        return ResponseEntity.ok(service.getYearSummary(year));
    }
}
