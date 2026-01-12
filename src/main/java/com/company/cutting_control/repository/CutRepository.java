package com.company.cutting_control.repository;

import com.company.cutting_control.domain.Cut;
import com.company.cutting_control.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CutRepository extends JpaRepository<Cut, Long> {

    List<Cut> findByCustomerAndActiveTrue(Customer customer);
}
 