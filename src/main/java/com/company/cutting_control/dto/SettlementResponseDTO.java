package com.company.cutting_control.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SettlementResponseDTO {

    private Long settlementId;
    private Long customerId;
    private LocalDate settlementDate;
    private Integer totalPieces;
    private BigDecimal totalAmount;
    private List<String> cutNumbers;

    public SettlementResponseDTO(Long settlementId,
                                 Long customerId,
                                 LocalDate settlementDate,
                                 Integer totalPieces,
                                 BigDecimal totalAmount,
                                 List<String> cutNumbers) {
        this.settlementId = settlementId;
        this.customerId = customerId;
        this.settlementDate = settlementDate;
        this.totalPieces = totalPieces;
        this.totalAmount = totalAmount;
        this.cutNumbers = cutNumbers;
    }

    public Long getSettlementId() {
        return settlementId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public Integer getTotalPieces() {
        return totalPieces;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public List<String> getCutNumbers() {
        return cutNumbers;
    }
}
