package com.example.bank.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bank.entity.Beneficiary;
import com.example.bank.entity.Customer;

public interface  BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {

    Optional<Beneficiary> findByIdAndCustomer(Long id,Customer customer);
    
}
