package com.evseminar.controller;

import com.evseminar.model.Customer;
import com.evseminar.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Show registration form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "register";
    }

    /**
     * Process registration.
     * The raw password is received as a separate @RequestParam,
     * NOT bound to the Customer entity, so it is never stored in plain text.
     * SHA-256 hashing is performed in the service layer.
     */
    @PostMapping("/register")
    public String processRegistration(@ModelAttribute Customer customer,
                                      @RequestParam("password") String rawPassword,
                                      Model model) {
        try {
            customerService.register(customer, rawPassword);
            model.addAttribute("email", customer.getEmail());
            return "verify";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("customer", customer);
            return "register";
        }
    }

    @GetMapping("/verify")
    public String verify(
            @RequestParam("email") String email,
            Model model) {

        model.addAttribute("email", email);
        return "verify";

    }

    // Verify email code
    @PostMapping("/verify")
    public String verifyEmail(@RequestParam String email,
                              @RequestParam String code,
                              Model model) {
        boolean verified = customerService.verifyEmail(email, code);
        if (verified) {
            model.addAttribute("message", "Registration successful! Please login.");
            return "login";
        } else {
            model.addAttribute("error", "Invalid verification code.");
            model.addAttribute("email", email);
            return "verify";
        }
    }

    // Show login form
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    /**
     * Process login.
     * The raw password is hashed using SHA-256 in the service layer
     * and compared with the stored hash in the database.
     */
    @PostMapping("/login")
    public String processLogin(@RequestParam String email,
                               @RequestParam String password,
                               HttpSession session, Model model) {
        Optional<Customer> customer = customerService.login(email, password);
        if (customer.isPresent()) {
            session.setAttribute("loggedInCustomer", customer.get());
            return "redirect:/seminar/vehicles";
        } else {
            model.addAttribute("error", "Invalid email or password.");
            return "login";
        }
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/customer/login";
    }
}
