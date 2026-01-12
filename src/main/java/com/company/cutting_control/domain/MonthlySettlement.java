package com.company.cutting_control.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "monthly_settlements",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"settlement_year", "settlement_month"})
    }
)
public class MonthlySettlement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "settlement_year", nullable = false)
    private int year;

    @Column(name = "settlement_month", nullable = false)
    private int month;

    @Column(name = "total_pieces")
    private Integer totalPieces;

    @Column(name = "total_amount", precision = 38, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "generated_at")
    private LocalDate generatedAt;

    protected MonthlySettlement() {}

    public MonthlySettlement(int year, int month, Integer totalPieces, BigDecimal totalAmount) {
        this.year = year;
        this.month = month;
        this.totalPieces = totalPieces;
        this.totalAmount = totalAmount;
        this.generatedAt = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public Integer getTotalPieces() {
        return totalPieces;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getGeneratedAt() {
        return generatedAt;
    }
}
