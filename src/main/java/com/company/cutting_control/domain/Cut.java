package com.company.cutting_control.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import com.company.cutting_control.domain.CutStatus;


@Entity
@Table(name = "cuts")
public class Cut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cutNumber;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false)
    private Integer packagesQuantity;

    @Column(nullable = false)
    private Integer piecesPerPackage;

    @Column(nullable = false)
    private Integer totalPieces;

    @Column(nullable = false)
    private BigDecimal pricePerPiece;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private boolean active = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CutStatus cutStatus;

    protected Cut() {
        // JPA
    }

    public Cut(String cutNumber,
               Customer customer,
               Integer packagesQuantity,
               Integer piecesPerPackage,
               BigDecimal pricePerPiece) {

        this.cutNumber = cutNumber;
        this.customer = customer;
        this.packagesQuantity = packagesQuantity;
        this.piecesPerPackage = piecesPerPackage;
        this.pricePerPiece = pricePerPiece;
        this.cutStatus = CutStatus.OPEN;

        this.totalPieces = packagesQuantity * piecesPerPackage;
        this.totalAmount = pricePerPiece.multiply(BigDecimal.valueOf(this.totalPieces));
    }

    // =====================
    // Regras de negócio
    // =====================
    public void close() {
        if (this.cutStatus == CutStatus.CLOSED) {
            throw new IllegalStateException("Cut is already closed");
        }

        this.active = false;
        this.cutStatus = CutStatus.CLOSED;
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

    public Customer getCustomer() {
        return customer;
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
    public Integer getTotalPieces() {
        return totalPieces;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public boolean isActive() {
        return active;
    }
    public CutStatus getCutStatus() {
        return cutStatus;
    }

}
