package com.fitnesstracker.fitness.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fitnesstracker.fitness.model.Exercise;
import com.fitnesstracker.fitness.model.WorkoutPlan;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
    List<Exercise> findByWorkoutPlan(WorkoutPlan workoutPlan);
}
