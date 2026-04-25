package com.evseminar.controller;

import com.evseminar.model.Customer;
import com.evseminar.model.ElectricVehicle;
import com.evseminar.model.SeminarRegistration;
import com.evseminar.service.SeminarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/seminar")
public class SeminarController {

    @Autowired
    private SeminarService seminarService;




    // Display all EV models
    @GetMapping("/vehicles")
    public String listVehicles(Model model) {
        List<ElectricVehicle> vehicles = seminarService.getUpcomingSeminarsBy3days();
        model.addAttribute("vehicles", vehicles);
        return "vehicles";
    }

    // Show registration form for a specific seminar
    @GetMapping("/register/{vehicleId}")
    public String showRegistrationForm(@PathVariable Integer vehicleId, Model model,
                                        HttpSession session) {
        Customer customer = (Customer) session.getAttribute("loggedInCustomer");
        if (customer == null) {
            return "redirect:/customer/login";
        }
        model.addAttribute("vehicleId", vehicleId);
        return "seminar-register";
    }

    // Process seminar registration
    @PostMapping("/register")
    public String registerForSeminar(@RequestParam Integer vehicleId,
                                      @RequestParam Integer seats,
                                      HttpSession session, Model model) {
        Customer customer = (Customer) session.getAttribute("loggedInCustomer");
        if (customer == null) {
            return "redirect:/customer/login";
        }
        try {
            SeminarRegistration reg = seminarService.registerForSeminar(customer, vehicleId, seats);
            model.addAttribute("registration", reg);
            return "registration-result";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "seminar-register";
        }
    }

    // View registration history
    @GetMapping("/history")
    public String viewHistory(HttpSession session, Model model) {
        Customer customer = (Customer) session.getAttribute("loggedInCustomer");
        if (customer == null) {
            return "redirect:/customer/login";
        }
        List<SeminarRegistration> registrations =
                seminarService.getRegistrationHistory(customer.getCustomerId());
        model.addAttribute("registrations", registrations);
        return "history";
    }

    // Cancel a registration
    @PostMapping("/cancel/{registrationId}")
    public String cancelRegistration(@PathVariable Integer registrationId,
                                      HttpSession session) {
        Customer customer = (Customer) session.getAttribute("loggedInCustomer");
        if (customer == null) {
            return "redirect:/customer/login";
        }
        seminarService.cancelRegistration(registrationId);
        return "redirect:/seminar/history";
    }
}
