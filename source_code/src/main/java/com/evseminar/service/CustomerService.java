package com.evseminar.service;

import com.evseminar.model.Customer;
import com.evseminar.repository.CustomerRepository;
import com.evseminar.util.SHA256Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.Random;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private EmailService emailService;

    /**
     * Register a new customer.
     * The plain-text password is hashed using SHA-256 before storing.
     */
    public Customer register(Customer customer, String rawPassword) {
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new RuntimeException("Email already registered.");
        }

        // Hash the password using SHA-256 before saving
        String passwordHash = SHA256Util.hash(rawPassword);
        customer.setPasswordHash(passwordHash);

        // Generate 6-digit verification code
        String code = String.format("%06d", new Random().nextInt(999999));
        customer.setVerificationCode(code);
        customer.setIsVerified(false);


        // Send verification email
        emailService.sendVerificationEmail(customer.getEmail(), code);

        Customer saved = customerRepository.save(customer);
        return saved;
    }

    /**
     * Verify the 6-digit email verification code.
     */
    public boolean verifyEmail(String email, String code) {
        Optional<Customer> optCustomer = customerRepository.findByEmail(email);
        if (optCustomer.isPresent()) {
            Customer customer = optCustomer.get();
            if (code.equals(customer.getVerificationCode())) {
                customer.setIsVerified(true);
                customer.setVerificationCode(null);
                customerRepository.save(customer);
                emailService.sendWelcomeEmail(customer.getEmail(), customer.getFirstName());
                return true;
            }
        }
        return false;
    }

    /**
     * Login with email and plain-text password.
     * The password is hashed using SHA-256 and compared with the stored hash.
     */
    public Optional<Customer> login(String email, String rawPassword) {
        Optional<Customer> optCustomer = customerRepository.findByEmail(email);
        if (optCustomer.isPresent() && optCustomer.get().getIsVerified()) {
            // Hash the input password and compare with stored hash
            if (SHA256Util.verify(rawPassword, optCustomer.get().getPasswordHash())) {
                return optCustomer;
            }
        }
        return Optional.empty();
    }
}
