package com.example.healthmitra.controller;

import com.example.healthmitra.model.UserVitals;
import com.example.healthmitra.repository.VitalsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/vitals")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private VitalsRepository repository;

    @PostMapping("/add")
    public ResponseEntity<UserVitals> addVitals(@RequestBody UserVitals vitals) {
        vitals.setRecordedAt(LocalDateTime.now());
        UserVitals saved = repository.save(vitals);
        return ResponseEntity.ok(saved);
    }

   @GetMapping("/{userId}")
public ResponseEntity<List<UserVitals>> getVitals(@PathVariable Long userId) { // Yahan Long change kiya
    return ResponseEntity.ok(repository.findByUserIdOrderByRecordedAtDesc(userId));
}
}