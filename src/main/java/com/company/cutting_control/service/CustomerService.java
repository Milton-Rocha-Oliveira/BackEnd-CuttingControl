package com.company.cutting_control.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.company.cutting_control.domain.Customer;
import com.company.cutting_control.dto.CustomerResponseDTO;
import com.company.cutting_control.exception.BusinessException;
import com.company.cutting_control.exception.ResourceNotFoundException;
import com.company.cutting_control.repository.CustomerRepository;


@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // ===== Regras de negócio =====

    public CustomerResponseDTO create(String name) {
        if (name == null || name.isBlank()) {
            throw new BusinessException("Customer name cannot be empty");
        }

        customerRepository.findByName(name)
                .ifPresent(c -> {
                    throw new BusinessException("Customer already exists");
                });

        Customer customer = customerRepository.save(new Customer(name));
        return toResponse(customer);
    }


    public List<CustomerResponseDTO> listActive() {
        return customerRepository.findByActiveTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }


    public void deactivate(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        customer.deactivate();
        customerRepository.save(customer);
    }

    private CustomerResponseDTO toResponse(Customer customer) {
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getActive());
    }
    public CustomerResponseDTO findById(Long customerId) {
    Customer customer = customerRepository.findById(customerId)
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

    return toResponse(customer);
    }

}
