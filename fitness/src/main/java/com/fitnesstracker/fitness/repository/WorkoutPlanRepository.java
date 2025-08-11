package com.fitnesstracker.fitness.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fitnesstracker.fitness.model.User;
import com.fitnesstracker.fitness.model.WorkoutPlan;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {
    List<WorkoutPlan> findByTrainer(User trainer);
}
