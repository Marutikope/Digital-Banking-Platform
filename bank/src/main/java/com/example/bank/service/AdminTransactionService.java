package com.example.bank.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bank.entity.Account;
import com.example.bank.entity.BankTransaction;
import com.example.bank.repository.AccountRepository;
import com.example.bank.repository.BankTransactionRepository;

@Service 
public class AdminTransactionService {

    private final BankTransactionRepository bankTransactionRepository;
    private final AccountRepository accountRepository;

   public AdminTransactionService(
        BankTransactionRepository bankTransactionRepository,
        AccountRepository accountRepository) {

    this.bankTransactionRepository = bankTransactionRepository;
    this.accountRepository = accountRepository;
}

    public List<BankTransaction> getAllTransactions(){
        return bankTransactionRepository.findAll();
    }

    public BankTransaction getTransactionById(Long id){

        return bankTransactionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Transaction not found with ID: " + id));
    }

    public List<BankTransaction> getTransactionsByAccountAndDateRange(
        Long accountId,
        LocalDateTime fromDate,
        LocalDateTime toDate) {

    Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new RuntimeException(
                    "Account not found with id: " + accountId));

    return bankTransactionRepository.findByAccountAndCreatedAtBetween(
            account, fromDate, toDate);
   }
    
}
