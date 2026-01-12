package com.company.cutting_control.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CutRequestDTO {

    private String cutNumber;
    private Long customerId;
    private Integer packagesQuantity;
    private Integer piecesPerPackage;
    private BigDecimal pricePerPiece;
    private LocalDate cutDate;

    public CutRequestDTO() {
    }

    public String getCutNumber() {
        return cutNumber;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Integer getPackagesQuantity() {
        return packagesQuantity;
    }

    public Integer getPiecesPerPackage() {
        return piecesPerPackage;
    }

    public BigDecimal getPricePerPiece() {
        return pricePerPiece;
    }

    public LocalDate getCutDate() {
        return cutDate;
    }
}
