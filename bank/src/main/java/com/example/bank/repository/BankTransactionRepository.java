package com.example.bank.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bank.entity.Account;
import com.example.bank.entity.BankTransaction;


public interface  BankTransactionRepository extends JpaRepository<BankTransaction, Long> {

    List<BankTransaction> findByAccount(Account account);

    List<BankTransaction> findByAccountAndCreatedAtBetween(
        Account account,
        LocalDateTime fromDate,
        LocalDateTime toDate
    );

    Page<BankTransaction> findByAccount(Account account,Pageable pageable);
    
    
}
