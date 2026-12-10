package com.example.bank.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bank.entity.Beneficiary;
import com.example.bank.repository.BeneficiaryRepository;

@Service 
public class BeneficiaryService {
    
    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryService(BeneficiaryRepository beneficiaryRepository){
        this.beneficiaryRepository = beneficiaryRepository;
    }

    public Beneficiary addBeneficiary(Beneficiary beneficiary){
        return beneficiaryRepository.save(beneficiary);
    }
   
    public List<Beneficiary> getAllBeneficiaries(){
        return beneficiaryRepository.findAll();
    }

    public void deleteBeneficiary(Long id){
        beneficiaryRepository.deleteById(id);
    }

    public Beneficiary getBeneficiaryById(Long id){

        return beneficiaryRepository.findById(id)
                  .orElseThrow();
    }
}
