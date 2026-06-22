package com.example.healthmitra.repository;

import com.example.healthmitra.model.UserVitals;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VitalsRepository extends JpaRepository<UserVitals, Long> {
    
    // Spring Boot automatically writes the SQL to fetch a user's health history, sorted by newest first!
    //List<UserVitals> findByUserIdOrderByRecordedAtDesc(String userId);
    //List<UserVitals> findByUserIdOrderByRecordedAtDesc(Long userId);
   List<UserVitals> findByUserIdOrderByRecordedAtDesc(Long userId);
}