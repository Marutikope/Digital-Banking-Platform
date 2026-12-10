package com.example.bank.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.entity.Account;
import com.example.bank.service.AdminAccountService;

@RestController 
@RequestMapping("/api/admin/accounts")
public class AdminAccountController{

    private final AdminAccountService adminAccountService;

    public AdminAccountController(AdminAccountService adminAccountService){
        this.adminAccountService = adminAccountService;
    }

    @GetMapping
    public List<Account> getAllAccounts(){
        return adminAccountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id){
        return adminAccountService.getAccountById(id);
    }

    @PutMapping("/{id}/block")
    public Account blockAccount(@PathVariable Long id){

        return adminAccountService.blockAccount(id);
    }

    @PutMapping("/{id}/active")
    public Account activeAccount(@PathVariable Long id){

        return adminAccountService.activeAccount(id);
    }
}
