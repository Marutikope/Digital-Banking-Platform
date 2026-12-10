package com.example.bank.Config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.bank.entity.Customer;
import com.example.bank.repository.CustomerRepository;

@Component
public class AdminDataInitializer implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminDataInitializer(CustomerRepository customerRepository,
                                PasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (customerRepository.findByEmail("admin@gmail.com").isEmpty()) {

            Customer admin = new Customer();

            admin.setFirstName("admin");
            admin.setLastName("Admin");
            admin.setEmail("admin@gmail.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setPhone("9999999999");
            admin.setRole("ADMIN");
            admin.setActive(true);

            customerRepository.save(admin);

            System.out.println("ADMIN account created successfully");

        } else {

            System.out.println("ADMIN account already exists");
        }
    }
}