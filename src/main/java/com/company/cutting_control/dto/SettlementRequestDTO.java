package com.company.cutting_control.dto;

import java.time.LocalDate;

public class SettlementRequestDTO {

    private Long customerId;
    private LocalDate settlementDate;

    public SettlementRequestDTO() {
    }

    public Long getCustomerId() {
        return customerId;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }
}
