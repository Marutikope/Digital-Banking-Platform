package com.example.bank.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.entity.BankTransaction;
import com.example.bank.repository.BankTransactionRepository;
import com.example.bank.service.AdminTransactionService;

@RestController 
@RequestMapping("/api/admin/transactions")
public class AdminTransactionController {

    private final BankTransactionRepository bankTransactionRepository;
    private final AdminTransactionService adminTransactionService;

    public AdminTransactionController(AdminTransactionService adminTransactionService,
             BankTransactionRepository bankTransactionRepository){
        this.adminTransactionService = adminTransactionService;
        this.bankTransactionRepository = bankTransactionRepository;
    }

    @GetMapping 
    public List<BankTransaction> getAllTransactions(){
        return adminTransactionService.getAllTransactions();
    }

    @GetMapping("/{id}") 
    public BankTransaction getTransactionById(@PathVariable Long id){

        return adminTransactionService.getTransactionById(id);
    }

   @GetMapping("/filter")
     public List<BankTransaction> getTransactionsByAccountAndDateRange(
        @RequestParam Long accountId,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {

    return adminTransactionService.getTransactionsByAccountAndDateRange(
            accountId, from, to);
}

    
    
}
