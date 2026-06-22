package com.example.healthmitra.controller;

import com.example.healthmitra.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    // Admin Dashboard Mapping
    @GetMapping("/admin/dashboard")
    public String showAdminDashboard(Model model) {
        // Total users ki count nikalna
        long totalUsers = userRepository.count();
        
        // Sabhi users ki list dena
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("totalUsers", totalUsers);
        
        return "admin-dashboard"; // Yeh "admin-dashboard.html" file ko load karega
    }
}