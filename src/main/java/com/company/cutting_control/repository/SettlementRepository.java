package com.company.cutting_control.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.cutting_control.domain.Customer;
import com.company.cutting_control.domain.Settlement;

public interface SettlementRepository extends JpaRepository<Settlement, Long> {

    List<Settlement> findByCustomer(Customer customer);

    List<Settlement> findBySettlementDateBetween(LocalDate start, LocalDate end);

    boolean existsByCustomerAndSettlementDate(Customer customer, LocalDate settlementDate);
}
