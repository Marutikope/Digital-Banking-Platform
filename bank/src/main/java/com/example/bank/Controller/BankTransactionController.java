package com.example.bank.Controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.DTO.AccountStatementResponse;
import com.example.bank.DTO.TransferRequest;
import com.example.bank.entity.Account;
import com.example.bank.entity.BankTransaction;
import com.example.bank.entity.Customer;
import com.example.bank.repository.AccountRepository;
import com.example.bank.repository.BankTransactionRepository;
import com.example.bank.repository.CustomerRepository;
import com.example.bank.service.BankTransactionService;

@RestController 
@RequestMapping("/api/transactions")
public class BankTransactionController {

    private final BankTransactionRepository bankTransactionRepository;
    private final BankTransactionService bankTransctionService;
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public BankTransactionController(BankTransactionService bankTransactionService,
     BankTransactionRepository bankTransactionRepository,
     CustomerRepository customerRepository,
     AccountRepository accountRepository){  
    this.bankTransctionService = bankTransactionService;
    this.bankTransactionRepository = bankTransactionRepository;
    this.customerRepository = customerRepository;
    this.accountRepository = accountRepository;
    }

    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(@RequestParam String accountNumber,
                                           @RequestParam BigDecimal amount,
                                           Authentication authentication){
                                          bankTransctionService.deposit(accountNumber, amount, authentication);    
                           
                                             return ResponseEntity.ok("Money deposited suessfully");
            
    }

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(
         @RequestParam String accountNumber,
         @RequestParam BigDecimal amount,
         Authentication authentication){

            bankTransctionService.withdraw(accountNumber, amount, authentication);

            return ResponseEntity.ok("Money withdrawn successfully");

    }

    @PostMapping("/transfer")
    public ResponseEntity<String> tranfer(
        @RequestBody TransferRequest request,
        Authentication authentication){

          bankTransctionService.transfer(request,authentication);
            return ResponseEntity.ok("Money transferred suessfully");


        }

       @GetMapping("/history")
       public ResponseEntity<List<BankTransaction>> getTransactionHistory(
        Authentication authentication){

          List<BankTransaction> transactions = bankTransctionService.getTransactionHistory(authentication);

          return ResponseEntity.ok(transactions);

        }


       @GetMapping("/statement")
        public ResponseEntity<List<AccountStatementResponse>> getAccountStatement(
          @RequestParam LocalDate fromDate,
           @RequestParam LocalDate toDate,
           Authentication authentication) {

           List<AccountStatementResponse> statement =
               bankTransctionService.getAccountStatement(
                    fromDate,
                    toDate,
                    authentication
            );

          return ResponseEntity.ok(statement);
     }

     @GetMapping("/transactions")
     public ResponseEntity<Page<BankTransaction>> getTransactions(
              @RequestParam int page,
              @RequestParam int size,
              Authentication authentication){

                String email = authentication.getName();

                Customer customer = customerRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Customer not found"));

                Account account = accountRepository.findByCustomer(customer)
                     .orElseThrow(() -> new RuntimeException("Account not found"));


                    Page<BankTransaction> transactions = bankTransctionService.getTransactions(
                        account,
                        page,
                        size
                    );

                    return ResponseEntity.ok(transactions);

                
              }
 

    

}
