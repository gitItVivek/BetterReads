package com.betterReadsbase.repository;

import com.betterReadsbase.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Optional: find by username or email
    User findByUsername(String username);
    User findByEmail(String email);
}
