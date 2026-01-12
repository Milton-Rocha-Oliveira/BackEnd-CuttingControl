package com.company.cutting_control.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "settlements")
public class Settlement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false)
    private LocalDate settlementDate;

    @Column(nullable = false)
    private Integer totalPieces;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    protected Settlement() {
        // JPA
    }

    public Settlement(Customer customer,
                      LocalDate settlementDate,
                      Integer totalPieces,
                      BigDecimal totalAmount) {

        this.customer = customer;
        this.settlementDate = settlementDate;
        this.totalPieces = totalPieces;
        this.totalAmount = totalAmount;
    }

    // =====================
    // Getters
    // =====================
    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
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
}
