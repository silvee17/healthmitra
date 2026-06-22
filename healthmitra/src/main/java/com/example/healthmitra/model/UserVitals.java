package com.example.healthmitra.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_vitals")
public class UserVitals {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String userId; // To distinguish between different users

    @Column(nullable = false)
    private int heartRate;

    @Column(nullable = false)
    private String bloodPressure; // Format: "120/80"

    @Column(nullable = false)
    private int bloodSugar;

    @Column(nullable = false)
    private LocalDateTime recordedAt;

    // Default Constructor required by JPA
    public UserVitals() {}

    // Constructor to easily create records
    public UserVitals(String userId, int heartRate, String bloodPressure, int bloodSugar, LocalDateTime recordedAt) {
        this.userId = userId;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
        this.bloodSugar = bloodSugar;
        this.recordedAt = recordedAt;
    }

    // Getters and Setters (Allows Spring Boot to read/write data)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public int getHeartRate() { return heartRate; }
    public void setHeartRate(int heartRate) { this.heartRate = heartRate; }

    public String getBloodPressure() { return bloodPressure; }
    public void setBloodPressure(String bloodPressure) { this.bloodPressure = bloodPressure; }

    public int getBloodSugar() { return bloodSugar; }
    public void setBloodSugar(int bloodSugar) { this.bloodSugar = bloodSugar; }

    public LocalDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; }
}