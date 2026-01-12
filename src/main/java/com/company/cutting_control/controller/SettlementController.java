package com.company.cutting_control.controller;

import com.company.cutting_control.domain.Settlement;
import com.company.cutting_control.domain.SettlementCut;
import com.company.cutting_control.dto.SettlementRequestDTO;
import com.company.cutting_control.dto.SettlementResponseDTO;
import com.company.cutting_control.repository.SettlementCutRepository;
import com.company.cutting_control.service.SettlementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/settlements")
public class SettlementController {

    private final SettlementService settlementService;
    private final SettlementCutRepository settlementCutRepository;

    public SettlementController(SettlementService settlementService,
                                SettlementCutRepository settlementCutRepository) {
        this.settlementService = settlementService;
        this.settlementCutRepository = settlementCutRepository;
    }

    @PostMapping
    public ResponseEntity<SettlementResponseDTO> closeSettlement(
            @RequestBody SettlementRequestDTO request) {

        LocalDate date = request.getSettlementDate() != null
                ? request.getSettlementDate()
                : LocalDate.now();

        Settlement settlement =
                settlementService.closeCustomerSettlement(
                        request.getCustomerId(),
                        date
                );

        List<String> cutNumbers = settlementCutRepository
                .findBySettlement(settlement)
                .stream()
                .map(SettlementCut::getCutNumber)
                .toList();

        SettlementResponseDTO response =
                new SettlementResponseDTO(
                        settlement.getId(),
                        settlement.getCustomer().getId(),
                        settlement.getSettlementDate(),
                        settlement.getTotalPieces(),
                        settlement.getTotalAmount(),
                        cutNumbers
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
