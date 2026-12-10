package com.example.bank.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountStatementResponse {

    private LocalDateTime date;
    private String transactionType;
    private BigDecimal debit;
    private BigDecimal credit;
    private BigDecimal balance;
    private String reference;

    public AccountStatementResponse() {
    }

    public AccountStatementResponse(
            LocalDateTime date,
            String transactionType,
            BigDecimal debit,
            BigDecimal credit,
            BigDecimal balance,
            String reference) {

        this.date = date;
        this.transactionType = transactionType;
        this.debit = debit;
        this.credit = credit;
        this.balance = balance;
        this.reference = reference;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public BigDecimal getDebit() {
        return debit;
    }

    public void setDebit(BigDecimal debit) {
        this.debit = debit;
    }

    public BigDecimal getCredit() {
        return credit;
    }

    public void setCredit(BigDecimal credit) {
        this.credit = credit;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
}