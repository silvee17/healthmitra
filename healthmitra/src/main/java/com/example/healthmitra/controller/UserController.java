package com.example.healthmitra.controller;

import com.example.healthmitra.model.User;
import com.example.healthmitra.model.UserVitals;
import com.example.healthmitra.repository.UserRepository;
import com.example.healthmitra.repository.VitalsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDateTime;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VitalsRepository vitalsRepository;

    @GetMapping("/")
    public String index() {
        return "redirect:/index.html"; 
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "user-list"; 
    }

    @GetMapping("/user/{id}/vitals")
    public String showUserVitals(@PathVariable Long id, Model model) {
        model.addAttribute("vitals", vitalsRepository.findByUserIdOrderByRecordedAtDesc(id));
        model.addAttribute("userId", id);
        return "user-details"; 
    }

    @PostMapping("/user/{id}/vitals/add")
    public String addVitals(@PathVariable Long id, 
                            @RequestParam("heartRate") int heartRate, 
                            @RequestParam("bloodPressure") String bloodPressure, 
                            @RequestParam("sugarLevel") int sugarLevel) { 
        
        UserVitals newVital = new UserVitals(); 
        newVital.setUserId(id);
        newVital.setHeartRate(heartRate);
        newVital.setBloodPressure(bloodPressure);
        newVital.setBloodSugar(sugarLevel);
        newVital.setRecordedAt(LocalDateTime.now());
        
        vitalsRepository.save(newVital);
        
        return "redirect:/user/" + id + "/vitals";
    }

    @PostMapping("/login-process")
    public String processLogin(@RequestParam("username") String username, 
                               @RequestParam("password") String password) {
        User user = userRepository.findByUsernameAndPassword(username, password);
        if (user != null) {
            return "redirect:/user/" + user.getId() + "/vitals";
        } else {
            return "redirect:/login.html?error=true";
        }
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "redirect:/register.html";
    }

    @PostMapping("/register-process")
    public String processRegistration(@RequestParam("fullName") String fullName, 
                                      @RequestParam("username") String username, 
                                      @RequestParam("email") String email, 
                                      @RequestParam("password") String password) {
        User newUser = new User();
        newUser.setFullName(fullName);
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(password);
        userRepository.save(newUser);
        return "redirect:/login.html";
    }
}