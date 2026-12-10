package com.example.bank.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bank.entity.Account;
import com.example.bank.repository.AccountRepository;

@Service 
public class AdminAccountService {

    private final AccountRepository accountRepository;

    public AdminAccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public List<Account> getAllAccounts(){
        return accountRepository.findAll();
    }

    public Account getAccountById(Long id){
         
        return accountRepository.findById(id)
         .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }

    public Account blockAccount(Long id){

        Account account = accountRepository.findById(id)
                 .orElseThrow(() -> new RuntimeException("Account not found with Id: " + id));

          account.setStatus("BLOCKED");

          return accountRepository.save(account);
    }

    public Account activeAccount(Long id){

        Account account = accountRepository.findById(id)
          .orElseThrow(() -> new RuntimeException("Account not found with id:" + id));

          account.setStatus("ACTIVE");

          return accountRepository.save(account);
    }
    
}
