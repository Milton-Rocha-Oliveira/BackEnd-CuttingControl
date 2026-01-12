package com.company.cutting_control.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "settlement_cuts")
public class SettlementCut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "settlement_id", nullable = false)
    private Settlement settlement;

    @Column(nullable = false)
    private String cutNumber;

    @Column(nullable = false)
    private Integer totalPieces;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    protected SettlementCut() {
        // JPA
    }

    public SettlementCut(Settlement settlement, Cut cut) {
        this.settlement = settlement;
        this.cutNumber = cut.getCutNumber();
        this.totalPieces = cut.getTotalPieces();
        this.totalAmount = cut.getTotalAmount();
    }

    // =====================
    // Getters
    // =====================
    public Long getId() {
        return id;
    }

    public String getCutNumber() {
        return cutNumber;
    }

    public Integer getTotalPieces() {
        return totalPieces;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}
