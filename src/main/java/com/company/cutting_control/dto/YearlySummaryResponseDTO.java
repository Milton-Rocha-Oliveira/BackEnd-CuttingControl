package com.company.cutting_control.dto;

import java.math.BigDecimal;

public class YearlySummaryResponseDTO {

    private int year;
    private Integer totalPieces;
    private BigDecimal totalAmount;
    private Double averageMonthlyPieces;
    private BigDecimal averageMonthlyAmount;

    public YearlySummaryResponseDTO(
            int year,
            Integer totalPieces,
            BigDecimal totalAmount,
            Double averageMonthlyPieces,
            BigDecimal averageMonthlyAmount
    ) {
        this.year = year;
        this.totalPieces = totalPieces;
        this.totalAmount = totalAmount;
        this.averageMonthlyPieces = averageMonthlyPieces;
        this.averageMonthlyAmount = averageMonthlyAmount;
    }

    public int getYear() {
        return year;
    }

    public Integer getTotalPieces() {
        return totalPieces;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public Double getAverageMonthlyPieces() {
        return averageMonthlyPieces;
    }

    public BigDecimal getAverageMonthlyAmount() {
        return averageMonthlyAmount;
    }
}
