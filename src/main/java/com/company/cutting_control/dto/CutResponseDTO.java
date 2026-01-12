package com.company.cutting_control.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.company.cutting_control.domain.CutStatus;

public class CutResponseDTO {

    private final Long id;
    private final String cutNumber;
    private final Long customerId;
    private final Integer totalPieces;
    private final BigDecimal totalAmount;
    private  LocalDate cutDate;
    private  CutStatus status;

    public CutResponseDTO(  Long id,
                            String cutNumber,
                            Long customerId,
                            String customerName,
                            Integer packagesQuantity,
                            Integer piecesPerPackage,
                            Integer totalPieces,
                            BigDecimal pricePerPiece,
                            BigDecimal totalAmount,
                            boolean active) {
        this.id = id;
        this.cutNumber = cutNumber;
        this.customerId = customerId;
        this.totalPieces = totalPieces;
        this.totalAmount = totalAmount;
        this.cutDate = cutDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getCutNumber() {
        return cutNumber;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Integer getTotalPieces() {
        return totalPieces;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getCutDate() {
        return cutDate;
    }

    public CutStatus getStatus() {
        return status;
    }
}
