package com.fitnesstracker.fitness.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fitnesstracker.fitness.dto.WorkoutPlanRequest;
import com.fitnesstracker.fitness.model.Exercise;
import com.fitnesstracker.fitness.model.User;
import com.fitnesstracker.fitness.model.WorkoutPlan;
import com.fitnesstracker.fitness.repository.UserRepository;
import com.fitnesstracker.fitness.repository.WorkoutPlanRepository;

@RestController
@RequestMapping("/api/plans")
public class WorkoutPlanController {

    @Autowired
    private WorkoutPlanRepository workoutPlanRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/create")
    public ResponseEntity<?> createWorkoutPlan(@RequestBody WorkoutPlanRequest request) {
        Optional<User> trainerOpt = userRepository.findById(request.getTrainerId());
        if (!trainerOpt.isPresent()) {
            return ResponseEntity.badRequest().body("Trainer ID not found");
        }

        User trainer = trainerOpt.get();
        WorkoutPlan plan = new WorkoutPlan();
        plan.setTitle(request.getTitle());
        plan.setTrainer(trainer);

        List<Exercise> exerciseList = request.getExercises().stream().map(exReq -> {
            Exercise exercise = new Exercise();
            exercise.setName(exReq.getName());
            exercise.setSets(exReq.getSets());
            exercise.setReps(exReq.getReps());
            exercise.setRestTimeSeconds(exReq.getRestTimeInSeconds());
            exercise.setWorkoutPlan(plan);
            return exercise;
        }).toList();

        plan.setExercises(exerciseList);
        workoutPlanRepository.save(plan);

        return ResponseEntity.ok("Workout plan created successfully");
    }
}
