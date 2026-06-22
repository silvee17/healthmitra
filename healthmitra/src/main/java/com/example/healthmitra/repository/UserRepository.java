package com.example.healthmitra.repository;

import com.example.healthmitra.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Ab Username AND Password dono match honge tabhi login hoga
    User findByUsernameAndPassword(String username, String password);
}
