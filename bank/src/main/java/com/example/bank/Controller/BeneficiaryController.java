package com.example.bank.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.entity.Beneficiary;
import com.example.bank.entity.Customer;
import com.example.bank.repository.CustomerRepository;
import com.example.bank.service.BeneficiaryService;

@RestController 
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;
    private final CustomerRepository customerRepository;

    public BeneficiaryController(BeneficiaryService beneficiaryService,
                                 CustomerRepository customerRepository){
        this.beneficiaryService = beneficiaryService;
        this.customerRepository = customerRepository;
    }

    @PostMapping
    public ResponseEntity<Beneficiary> addBeneficiary(@RequestBody Beneficiary beneficiary,
                                       Authentication authentication){

          String email = authentication.getName();
          
          Customer customer = customerRepository.findByEmail(email)
              .orElseThrow(() -> new RuntimeException("Customer not found"));

              beneficiary.setCustomer(customer);

        Beneficiary savedBeneficiary = 
                          beneficiaryService.addBeneficiary(beneficiary);

        return ResponseEntity.ok(savedBeneficiary);
    }

    @GetMapping
    public ResponseEntity<List<Beneficiary>> getAllBeneficiaries(){

        List<Beneficiary> beneficiaries = beneficiaryService.getAllBeneficiaries();

        return ResponseEntity.ok(beneficiaries);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBeneficiary(@PathVariable Long id){

        beneficiaryService.deleteBeneficiary(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("{id}")
    public ResponseEntity<Beneficiary> getBeneficiaryById(@PathVariable Long id){

        return ResponseEntity.ok(beneficiaryService.getBeneficiaryById(id));
    }
    
}
