package com.example.bank.Controller;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.entity.Account;
import com.example.bank.service.AccountService;



@RestController 
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping("/create")
    public Account createAccount(@RequestBody Account account,
                                Authentication authentication){
    
     String email = authentication.getName();
     return accountService.createAccount(account,email);

    }

    @GetMapping("/balance")
     public ResponseEntity<BigDecimal> getBalance(
        Authentication authentication) {

    BigDecimal balance = accountService.getBalance(authentication);
    return ResponseEntity.ok(balance);
}
}
