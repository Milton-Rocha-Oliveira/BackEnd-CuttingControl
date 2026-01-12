package com.company.cutting_control.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import com.company.cutting_control.domain.MonthlySettlement;

public interface MonthlySettlementRepository
        extends JpaRepository<MonthlySettlement, Long> {

    boolean existsByYearAndMonth(int year, int month);
    
    List<MonthlySettlement> findByYear(int year);
}
