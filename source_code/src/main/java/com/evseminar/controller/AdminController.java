package com.evseminar.controller;

import com.evseminar.model.Customer;
import com.evseminar.model.ElectricVehicle;
import com.evseminar.model.SeminarRegistration;
import com.evseminar.repository.CustomerRepository;
import com.evseminar.repository.ElectricVehicleRepository;
import com.evseminar.repository.SeminarRegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ElectricVehicleRepository vehicleRepository;

    @Autowired
    private SeminarRegistrationRepository registrationRepository;

    // Admin Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Customer> allCustomers = customerRepository.findAll();
        List<ElectricVehicle> allVehicles = vehicleRepository.findAll();
        List<SeminarRegistration> allRegistrations = registrationRepository.findAll();

        long waitlistCount = allRegistrations.stream()
                .filter(r -> "Wait".equals(r.getStatus()))
                .count();

        // Get recent 10 registrations (sorted by date desc)
        List<SeminarRegistration> recentRegistrations = allRegistrations.stream()
                .sorted((a, b) -> b.getRegistrationDate().compareTo(a.getRegistrationDate()))
                .limit(10)
                .toList();

        model.addAttribute("totalCustomers", allCustomers.size());
        model.addAttribute("totalRegistrations", allRegistrations.size());
        model.addAttribute("totalVehicles", allVehicles.size());
        model.addAttribute("waitlistCount", waitlistCount);
        model.addAttribute("recentRegistrations", recentRegistrations);
        model.addAttribute("allCustomers", allCustomers);
        model.addAttribute("allVehicles", allVehicles);

        // For the add vehicle form
        if (!model.containsAttribute("newVehicle")) {
            model.addAttribute("newVehicle", new ElectricVehicle());
        }

        return "admin/dashboard";
    }

    // Add New Vehicle (EV Seminar Product)
    @PostMapping("/addVehicle")
    public String addVehicle(@ModelAttribute("newVehicle") ElectricVehicle vehicle,
                             RedirectAttributes redirectAttributes) {
        try {
            // Validate required fields
            if (vehicle.getModelNumber() == null || vehicle.getModelNumber().trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("addError", "Model Number is required.");
                redirectAttributes.addFlashAttribute("newVehicle", vehicle);
                redirectAttributes.addFlashAttribute("showAddForm", true);
                return "redirect:/admin/dashboard";
            }
            if (vehicle.getUnitPrice() == null) {
                redirectAttributes.addFlashAttribute("addError", "Unit Price is required.");
                redirectAttributes.addFlashAttribute("newVehicle", vehicle);
                redirectAttributes.addFlashAttribute("showAddForm", true);
                return "redirect:/admin/dashboard";
            }
            if (vehicle.getSeminarDate() == null) {
                redirectAttributes.addFlashAttribute("addError", "Seminar Date is required.");
                redirectAttributes.addFlashAttribute("newVehicle", vehicle);
                redirectAttributes.addFlashAttribute("showAddForm", true);
                return "redirect:/admin/dashboard";
            }
            if (vehicle.getMaxSeats() == null || vehicle.getMaxSeats() <= 0) {
                redirectAttributes.addFlashAttribute("addError", "Max Seats must be greater than 0.");
                redirectAttributes.addFlashAttribute("newVehicle", vehicle);
                redirectAttributes.addFlashAttribute("showAddForm", true);
                return "redirect:/admin/dashboard";
            }

            // Set default values
            vehicle.setCurrentSeats(0);
            if (vehicle.getPictureUrl() == null || vehicle.getPictureUrl().trim().isEmpty()) {
                vehicle.setPictureUrl("/images/ev-default.png");
            }

            // Save to database
            vehicleRepository.save(vehicle);

            redirectAttributes.addFlashAttribute("addSuccess",
                    "Vehicle \"" + vehicle.getModelNumber() + "\" has been added successfully!");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("addError",
                    "Failed to add vehicle: " + e.getMessage());
            redirectAttributes.addFlashAttribute("newVehicle", vehicle);
            redirectAttributes.addFlashAttribute("showAddForm", true);
        }

        return "redirect:/admin/dashboard";
    }
}