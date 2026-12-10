package com.example.bank.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.bank.security.JwtAuthenticationFilter;

@Configuration 
public class SecurityConfig {

    private final JwtAuthenticationFilter JwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter){
        this.JwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean 
    public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{

        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(auth -> auth
            .requestMatchers("/customer-registration.html",
                                            "/css/**",
                                            "/js/**",
                                            "/banking-home.html",
                                            "/account-creation.html",
                                            "/account-details.html",
                                            "/api/customers/register",
                                          "/api/auth/login",
                                          "/deposit.html",
                                          "/withdraw.html",
                                          "/transfer.html",
                                          "/transaction-history.html",
                                          "/check-balance.html",
                                          "/beneficiary.html",
                                          "/account-statement.html",
                                          "/login.html",
                                          "/admin-customer.html",
                                          "/favicon.ico",
                                          "/admin-customer.js",
                                          "/admin-dashboard.html",
                                          "/admin-dashboard.js",
                                          "/admin-account.html",
                                          "/admin-account.js",
                                          "/admin-transaction.html",
                                          "/admin-transaction.js"
                                          ).permitAll()

                                          .requestMatchers("/api/admin/**").hasRole("ADMIN")
            .anyRequest().authenticated()
        );

        http.addFilterBefore(JwtAuthenticationFilter,
               UsernamePasswordAuthenticationFilter.class);

        return http.build();
        
    }

    @Bean 
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean 
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)throws Exception{

        return configuration.getAuthenticationManager();

                }
    
}
