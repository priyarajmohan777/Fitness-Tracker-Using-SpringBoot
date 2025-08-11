package com.fitnesstracker.fitness.repository;

import com.fitnesstracker.fitness.model.ExerciseLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ExerciseLogRepository extends JpaRepository<ExerciseLog, Long> {
    List<ExerciseLog> findByUserIdAndDateBetween(Long userId, LocalDate start, LocalDate end);
}
