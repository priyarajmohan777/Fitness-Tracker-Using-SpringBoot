package com.fitnesstracker.fitness.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fitnesstracker.fitness.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
