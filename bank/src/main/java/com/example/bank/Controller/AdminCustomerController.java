package com.example.bank.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.entity.Customer;
import com.example.bank.service.AdminCustomerService;

@RestController 
@RequestMapping("api/admin/customers")
public class AdminCustomerController {

    private final AdminCustomerService adminCustomerService;

    public AdminCustomerController(AdminCustomerService adminCustomerService){
        this.adminCustomerService = adminCustomerService;
    }

    @GetMapping 
    public List<Customer> getAllCustomers(){
        return adminCustomerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id){
        return adminCustomerService.getCustomerById(id);
    }

    @PutMapping("/{id}/block")
    public Customer blockCustomer(@PathVariable Long id){
        return adminCustomerService.blockCustomer(id);
    }

    @PutMapping("/{id}/unblock")
    public Customer unblockCustomer(@PathVariable Long id){
        return adminCustomerService.unblockCustomer(id);
    }
    
}
