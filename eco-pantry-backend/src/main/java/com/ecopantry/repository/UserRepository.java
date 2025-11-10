package com.ecopantry.repository;

import com.ecopantry.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (for login or validation)
    User findByEmail(String email);
}
