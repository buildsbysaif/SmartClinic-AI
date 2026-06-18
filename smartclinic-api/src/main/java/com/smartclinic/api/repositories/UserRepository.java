package com.smartclinic.api.repositories;

import com.smartclinic.api.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository 
public interface UserRepository extends JpaRepository<User, Long> {
    
    // We don't have to write the SQL for this!
    // Spring Boot parses the method name "findByEmail" and automatically writes: SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);
    
}