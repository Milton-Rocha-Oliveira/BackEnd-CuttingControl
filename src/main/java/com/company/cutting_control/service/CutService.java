package com.company.cutting_control.service;

import com.company.cutting_control.domain.Cut;
import com.company.cutting_control.domain.Customer;
import com.company.cutting_control.dto.CutRequestDTO;
import com.company.cutting_control.exception.BusinessException;
import com.company.cutting_control.repository.CutRepository;
import com.company.cutting_control.repository.CustomerRepository;
import com.company.cutting_control.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CutService {

    private final CutRepository cutRepository;
    private final CustomerRepository customerRepository;

    public CutService(CutRepository cutRepository,
                      CustomerRepository customerRepository) {
        this.cutRepository = cutRepository;
        this.customerRepository = customerRepository;
    }

    /**
     * Cria um novo corte
     */
    public Cut create(CutRequestDTO dto) {

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new BusinessException("Customer not found"));

        Cut cut = new Cut(
                dto.getCutNumber(),
                customer,
                dto.getPackagesQuantity(),
                dto.getPiecesPerPackage(),
                dto.getPricePerPiece()
        );

        return cutRepository.save(cut);
    }

    /**
     * Lista cortes ativos de um cliente
     */
    public List<Cut> listActiveByCustomer(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new BusinessException("Customer not found"));

        return cutRepository.findByCustomerAndActiveTrue(customer);
    }
    /**
     * Fecha um corte individual
     */
    public void closeCut(Long cutId) {

        Cut cut = cutRepository.findById(cutId)
                .orElseThrow(() -> new ResourceNotFoundException("Cut not found"));

        cut.close(); // regra de negócio na entity

        cutRepository.save(cut);
    }

}
