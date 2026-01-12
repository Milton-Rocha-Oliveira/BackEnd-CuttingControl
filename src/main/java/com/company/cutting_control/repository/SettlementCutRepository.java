package com.company.cutting_control.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.cutting_control.domain.Settlement;
import com.company.cutting_control.domain.SettlementCut;

public interface SettlementCutRepository extends JpaRepository<SettlementCut, Long> {

    List<SettlementCut> findBySettlement(Settlement settlement);
}
