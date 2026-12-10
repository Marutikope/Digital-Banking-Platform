package com.example.bank.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bank.entity.Customer;
import com.example.bank.repository.CustomerRepository;

@Service 
public class AdminCustomerService {

    private final CustomerRepository customerRepository;

    public AdminCustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id){
        return customerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Customer not found with id:" + id));
    }
    
    public Customer blockCustomer(Long id){
        Customer customer = customerRepository.findById(id)
           .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));

           customer.setActive(false);

           return customerRepository.save(customer);
    }

    public Customer unblockCustomer(Long id){

        Customer customer = customerRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Customer not found with id:" +id));
    
        customer.setActive(true);

        return customerRepository.save(customer);

    }
}
