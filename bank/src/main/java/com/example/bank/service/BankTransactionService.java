package com.example.bank.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bank.DTO.AccountStatementResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.example.bank.DTO.TransferRequest;
import com.example.bank.entity.Account;
import com.example.bank.entity.BankTransaction;
import com.example.bank.entity.Beneficiary;
import com.example.bank.entity.Customer;
import com.example.bank.repository.AccountRepository;
import com.example.bank.repository.BankTransactionRepository;
import com.example.bank.repository.BeneficiaryRepository;
import com.example.bank.repository.CustomerRepository;

@Service
public class BankTransactionService {

        private final BankTransactionRepository bankTransactionRepository;
        private final AccountRepository accountRepository;
        private final CustomerRepository customerRepository;
        private final BeneficiaryRepository beneficiaryRepository;

        public BankTransactionService(
                        BankTransactionRepository bankTransactionRepository,
                        AccountRepository accountRepository,
                        CustomerRepository customerRepository,
                        BeneficiaryRepository beneficiaryRepository) {

                this.bankTransactionRepository = bankTransactionRepository;
                this.accountRepository = accountRepository;
                this.customerRepository = customerRepository;
                this.beneficiaryRepository = beneficiaryRepository;
        }

        @Transactional
        public void deposit(
                        String accountNumber,
                        BigDecimal amount,
                        Authentication authentication) {

                System.out.println("Account Number received: [" + accountNumber + "]");

                String email = authentication.getName();

                System.out.println("Logged in email: [" + email + "]");

                Customer customer = customerRepository.findByEmail(email)
                                .orElseThrow(() -> new RuntimeException("Customer not found"));

                Account account = accountRepository
                                .findByAccountNumber(accountNumber)
                                .orElseThrow(() -> new RuntimeException("Account not found"));

                if (account.getCustomer().getId() != customer.getId()) {
                        throw new RuntimeException(
                                        "You are not authorized to deposit into this account");
                }

                if (amount == null ||
                                amount.compareTo(BigDecimal.ZERO) <= 0) {

                        throw new RuntimeException(
                                        "Deposit amount must be greater than Zero");
                }

                if (!"ACTIVE".equals(account.getStatus())) {
                        throw new RuntimeException(
                                        "Account is not active");
                }

                account.setBalance(
                                account.getBalance().add(amount));

                accountRepository.save(account);

                BankTransaction transaction = new BankTransaction();

                transaction.setTransactionReference("TXN-" + UUID.randomUUID());
                transaction.setAccount(account);
                transaction.setType("DEPOSIT");
                transaction.setAmount(amount);
                transaction.setBalanceAfter(account.getBalance());
                transaction.setStatus("SUCCESS");
                transaction.setDescription("Money deposited");
                transaction.setCreatedAt(LocalDateTime.now());

                bankTransactionRepository.save(transaction);
        }

        public void withdraw(
                        String accountNumber,
                        BigDecimal amount,
                        Authentication authentication) {

                String email = authentication.getName();

                Customer customer = customerRepository.findByEmail(email)
                                .orElseThrow(() -> new RuntimeException("Customer not found"));

                Account account = accountRepository.findByAccountNumber(accountNumber)
                                .orElseThrow(() -> new RuntimeException("Account not found"));

                if (account.getCustomer().getId() != customer.getId()) {
                        throw new RuntimeException("you not authorized to withdraw from this account");
                }

                if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                        throw new RuntimeException("Withdrawal amount nust be greater than zero");
                }

                if (!"ACTIVE".equals(account.getStatus())) {
                        throw new RuntimeException("Account is not active");
                }

                if (account.getBalance().compareTo(amount) < 0) {
                        throw new RuntimeException("Insufficient balance");
                }

                account.setBalance(account.getBalance().subtract(amount));

                accountRepository.save(account);

                BankTransaction transaction = new BankTransaction();

                transaction.setTransactionReference("TXN-" + UUID.randomUUID());
                transaction.setAccount(account);
                transaction.setType("WITHDRAW");
                transaction.setAmount(amount);
                transaction.setBalanceAfter(account.getBalance());
                transaction.setStatus("SUCCESS");
                transaction.setDescription("Money withdrawn");
                transaction.setCreatedAt(LocalDateTime.now());

                bankTransactionRepository.save(transaction);

        }

        @Transactional
        public void transfer(
                        TransferRequest request,
                        Authentication authentication) {

                String email = authentication.getName();

                Customer customer = customerRepository.findByEmail(email)
                                .orElseThrow(() -> new RuntimeException("Customer not found"));

                System.out.println("LOGIN EMAIL = " + email);
                System.out.println("LOGIN CUSTOMER ID = " + customer.getId());
                System.out.println("BENEFICIARY ID = " + request.getBeneficiaryId());

                Long beneficiaryId = request.getBeneficiaryId();

                Beneficiary beneficiary = beneficiaryRepository
                                .findByIdAndCustomer(beneficiaryId, customer)
                                .orElseThrow(() -> new RuntimeException(
                                                "Beneficiary not found or not owned by customer"));

                String fromAccountNumber = request.getFromAccountNumber();

                Account fromAccount = accountRepository
                                .findByAccountNumber(fromAccountNumber)
                                .orElseThrow(() -> new RuntimeException("Sender account not found"));

                if (!fromAccount.getCustomer().getId().equals(customer.getId())) {
                        throw new RuntimeException("you are not authorized to transfer from this account");
                }

                String toAccountNumber = beneficiary.getAccountNumber();

                Account toAccount = accountRepository
                                .findByAccountNumber(toAccountNumber)
                                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

                BigDecimal amount = request.getAmount();

                if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                        throw new RuntimeException("Transafer amount must be greater than Zero");
                }

                if (fromAccount.getBalance().compareTo(amount) < 0) {
                        throw new RuntimeException("Insufficient balance");
                }

                if (fromAccount.getId().equals(toAccount.getId())) {
                        throw new RuntimeException("Sender and receiver accounts must be different");

                }

                if (!"ACTIVE".equals(fromAccount.getStatus())) {
                        throw new RuntimeException("Sender Account is not Active");
                }

                if (!"ACTIVE".equals(toAccount.getStatus())) {
                        throw new RuntimeException("Recevier account is not active");
                }

                fromAccount.setBalance(
                                fromAccount.getBalance().subtract(amount));

                accountRepository.save(fromAccount);

                toAccount.setBalance(
                                toAccount.getBalance().add(amount));

                accountRepository.save(toAccount);

                BankTransaction senderTransaction = new BankTransaction();

                senderTransaction.setTransactionReference("TXN-" + UUID.randomUUID());
                senderTransaction.setAccount(fromAccount);
                senderTransaction.setType("TRANSFER");
                senderTransaction.setAmount(amount);
                senderTransaction.setBalanceAfter(fromAccount.getBalance());
                senderTransaction.setStatus("SUCCESS");
                senderTransaction.setDescription("Money transaferred to" + toAccount.getAccountNumber());
                senderTransaction.setCreatedAt(LocalDateTime.now());
                bankTransactionRepository.save(senderTransaction);

                BankTransaction receiverTransaction = new BankTransaction();
                receiverTransaction.setAccount(toAccount);
                receiverTransaction.setType("TRANSFER");
                receiverTransaction.setAmount(amount);
                receiverTransaction.setBalanceAfter(toAccount.getBalance());

                receiverTransaction.setStatus("SUCCESS");
                receiverTransaction.setDescription("Money received from " + fromAccount.getAccountNumber());
                receiverTransaction.setCreatedAt(LocalDateTime.now());
                bankTransactionRepository.save(receiverTransaction);

        }

        public List<BankTransaction> getTransactionHistory(
                        Authentication authentication) {

                String email = authentication.getName();

                Customer customer = customerRepository.findByEmail(email)
                                .orElseThrow(() -> new RuntimeException("Customer not found"));

                Account account = accountRepository.findByCustomer(customer)
                                .orElseThrow(() -> new RuntimeException("Account not found"));

                List<BankTransaction> transactions = bankTransactionRepository.findByAccount(account);

                return transactions;
        }

        @Transactional(readOnly = true)
        public List<AccountStatementResponse> getAccountStatement(
                        LocalDate fromDate,
                        LocalDate toDate,
                        Authentication authentication) {

                if (fromDate == null || toDate == null) {
                        throw new RuntimeException("From date and to date are required");
                }

                if (fromDate.isAfter(toDate)) {
                        throw new RuntimeException("from date cannot be after To date");
                }

                String email = authentication.getName();

                Customer customer = customerRepository.findByEmail(email)
                                .orElseThrow(() -> new RuntimeException("Customer not foud"));

                Account account = accountRepository.findByCustomer(customer)
                                .orElseThrow(() -> new RuntimeException("Account not found"));

                LocalDateTime fromDateTime = fromDate.atStartOfDay();

                LocalDateTime toDateTime = toDate.atTime(23, 59, 59);

                List<BankTransaction> transactions = bankTransactionRepository.findByAccountAndCreatedAtBetween(account,
                                fromDateTime, toDateTime);

                if (transactions.isEmpty()) {
                        throw new RuntimeException("No transactions found for selected date range");
                }

                transactions.sort(Comparator.comparing(BankTransaction::getCreatedAt));

                BigDecimal runningBalance = account.getBalance();

                List<AccountStatementResponse> statement = new ArrayList<>();

                for (BankTransaction transaction : transactions) {

                        BigDecimal debit = BigDecimal.ZERO;
                        BigDecimal credit = BigDecimal.ZERO;

                        if ("DEPOSIT".equalsIgnoreCase(transaction.getType())) {

                                credit = transaction.getAmount();
                                runningBalance = runningBalance.subtract(credit);

                        } else if ("WITHDRAW".equalsIgnoreCase(transaction.getType())) {

                                debit = transaction.getAmount();
                                runningBalance = runningBalance.add(debit);
                        } else if ("TRANSFER".equalsIgnoreCase(transaction.getType())) {

                                debit = transaction.getAmount();

                                runningBalance = runningBalance.add(debit);
                        }

                        statement.add(
                                        new AccountStatementResponse(
                                                        transaction.getCreatedAt(),
                                                        transaction.getType(),
                                                        debit,
                                                        credit,
                                                        runningBalance,
                                                        transaction.getTransactionReference()));

                }
                return statement;
        }

        @Transactional(readOnly = true)
        public Page<BankTransaction> getTransactions(
                        Account account,
                        int page,
                        int size) {

                Pageable pageable = PageRequest.of(page, size);

                return bankTransactionRepository.findByAccount(account, pageable);
        }

}
