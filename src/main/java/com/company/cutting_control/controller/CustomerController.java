package com.company.cutting_control.controller;

import com.company.cutting_control.dto.ApiResponseDTO;
import com.company.cutting_control.dto.CustomerRequestDTO;
import com.company.cutting_control.dto.CustomerResponseDTO;
import com.company.cutting_control.service.CustomerService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // CREATE CUSTOMER
    @PostMapping
    public ResponseEntity<ApiResponseDTO<CustomerResponseDTO>> create(
            @RequestBody CustomerRequestDTO dto
    ) {
        CustomerResponseDTO response = customerService.create(dto.getName());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(response));
    }

    // LIST ACTIVE CUSTOMERS
    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<CustomerResponseDTO>>> listActive() {
        return ResponseEntity.ok(
                ApiResponseDTO.success(customerService.listActive())
        );
    }

    // DEACTIVATE CUSTOMER
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponseDTO<Void>> deactivate(
            @PathVariable Long id
    ) {
        customerService.deactivate(id);
        return ResponseEntity.ok(ApiResponseDTO.success(null));
    }
    @GetMapping("/{customerId}")
    public ResponseEntity<ApiResponseDTO<CustomerResponseDTO>> findById(
            @PathVariable Long customerId
    ) {
        return ResponseEntity.ok(
                ApiResponseDTO.success(customerService.findById(customerId))
        );
}

}
