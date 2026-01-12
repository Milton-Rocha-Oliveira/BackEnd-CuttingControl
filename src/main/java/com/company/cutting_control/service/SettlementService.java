package com.company.cutting_control.service;

import com.company.cutting_control.domain.Cut;
import com.company.cutting_control.domain.Customer;
import com.company.cutting_control.domain.Settlement;
import com.company.cutting_control.domain.SettlementCut;
import com.company.cutting_control.exception.BusinessException;
import com.company.cutting_control.repository.CutRepository;
import com.company.cutting_control.repository.CustomerRepository;
import com.company.cutting_control.repository.SettlementCutRepository;
import com.company.cutting_control.repository.SettlementRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class SettlementService {

    private final SettlementRepository settlementRepository;
    private final SettlementCutRepository settlementCutRepository;
    private final CustomerRepository customerRepository;
    private final CutRepository cutRepository;

    public SettlementService( 
            SettlementRepository settlementRepository,
            SettlementCutRepository settlementCutRepository,
            CustomerRepository customerRepository,
            CutRepository cutRepository
    ) {
        this.settlementRepository = settlementRepository;
        this.settlementCutRepository = settlementCutRepository;
        this.customerRepository = customerRepository;
        this.cutRepository = cutRepository;
    }

    @Transactional
    public Settlement closeCustomerSettlement(Long customerId, LocalDate settlementDate) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new BusinessException("Customer not found"));

        if (settlementRepository.existsByCustomerAndSettlementDate(customer, settlementDate)) {
            throw new BusinessException("Settlement already exists for this date");
        }

        List<Cut> openCuts = cutRepository.findByCustomerAndActiveTrue(customer);

        if (openCuts.isEmpty()) {
            throw new BusinessException("Customer has no open cuts to settle");
        }

        int totalPieces = openCuts.stream()
                .mapToInt(Cut::getTotalPieces)
                .sum();

        BigDecimal totalAmount = openCuts.stream()
                .map(Cut::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Settlement settlement = new Settlement(
                customer,
                settlementDate,
                totalPieces,
                totalAmount
        );

        settlement = settlementRepository.save(settlement);

        for (Cut cut : openCuts) {
            SettlementCut settlementCut = new SettlementCut(settlement, cut);
            settlementCutRepository.save(settlementCut);

            cut.close();
            cutRepository.save(cut);
        }

        return settlement;
    }
}
