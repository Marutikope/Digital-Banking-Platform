package com.example.bank.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.bank.entity.Account;
import com.example.bank.entity.Customer;


public interface  AccountRepository extends JpaRepository<Account, Long> {

    @Query("SELECT MAX(a.accountNumber) FROM Account a")
    String findMaxAccountNumber();

    Optional<Account> findByAccountNumber(String accountNumber);

   Optional<Account> findByCustomer(Customer customer);
}
