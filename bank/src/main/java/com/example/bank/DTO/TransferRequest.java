package com.example.bank.DTO;

import java.math.BigDecimal;

public class TransferRequest {

    private String fromAccountNumber;
    private Long beneficiaryId;
    private BigDecimal amount;
    
    public TransferRequest(){

    }

    public String getFromAccountNumber() {
        return fromAccountNumber;
    }

    public void setFromAccountNumber(String fromAccountNumber) {
        this.fromAccountNumber = fromAccountNumber;
    }

     public Long getBeneficiaryId() {
     return beneficiaryId;
    }

    public void setBeneficiaryId(Long beneficiaryId) {
    this.beneficiaryId = beneficiaryId;
   }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }



}
