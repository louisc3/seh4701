package com.evseminar.controller;

import com.evseminar.model.ElectricVehicle;
import com.evseminar.service.SeminarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private SeminarService seminarService;

    // Home page
    @GetMapping("/")
    public String home(Model model) {
        List<ElectricVehicle> upcomingVehicles = seminarService.getUpcomingSeminars();
        model.addAttribute("upcomingVehicles", upcomingVehicles);
        model.addAttribute("currentPage", "home");
        return "index";
    }
}
