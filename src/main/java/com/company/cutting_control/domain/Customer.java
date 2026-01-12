package com.company.cutting_control.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String name;

    @Column(nullable = false)
    private Boolean active = true;

    protected Customer() {
        // construtor protegido exigido pelo JPA
    }

    public Customer(String name) {
        this.name = name;
        this.active = true;
    }

    // ===== Getters =====

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Boolean getActive() {
        return active;
    }

    // ===== Regras de domínio =====

    public void deactivate() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }
}
