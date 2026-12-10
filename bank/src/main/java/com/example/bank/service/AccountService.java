package com.example.bank.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.bank.entity.Account;
import com.example.bank.entity.Customer;
import com.example.bank.repository.AccountRepository;
import com.example.bank.repository.CustomerRepository;

@Service 
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountService(AccountRepository accountRepository ,
                          CustomerRepository customerRepository){
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    public Account createAccount(Account account ,String email){
        String lastAccountNumber = accountRepository.findMaxAccountNumber();

        String newAccountNumber;

        if(lastAccountNumber == null){
            newAccountNumber = "1000000001";
        }else{
            long nextNumber = Long.parseLong(lastAccountNumber) + 1;

            newAccountNumber = String.valueOf(nextNumber);
        }

        account.setAccountNumber(newAccountNumber);

        String accountType = account.getAccountType();

        if(! accountType.equals("Savings") && !accountType.equals("Current")){
            throw new RuntimeException("Invalid account type");
        }

        String bankName = account.getBankName();

        if(!bankName.equals("Bank of India")
                     && !bankName.equals("State Bank of India")
                     && !bankName.equals("HDFC Bank")
                     && !bankName.equals("ICICI Bank")
                     && !bankName.equals("Axis Bank")
                     && !bankName.equals("Punjab National Bank")
                     && !bankName.equals("Bank of Baroda")){

                        throw new RuntimeException("Inavlid bank name");
                     }

           if(account.getBalance().compareTo(BigDecimal.ZERO) < 0){
            throw new RuntimeException("Initial deposit cannot be negative");
           }    
           
           account.setStatus("ACTIVE");

           account.setCreatedAt(LocalDateTime.now());

           Customer customer = customerRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Customer not found"));

            account.setCustomer(customer);

           return accountRepository.save(account);
    }

    public BigDecimal getBalance(Authentication authentication){
        String email = authentication.getName();

        Customer customer = customerRepository.findByEmail(email)
                         .orElseThrow(() -> new RuntimeException("Customer not found"));

      Account account = accountRepository.findByCustomer(customer)
           .orElseThrow(() -> new RuntimeException("Account not Found"));

           return account.getBalance();
    }

}
