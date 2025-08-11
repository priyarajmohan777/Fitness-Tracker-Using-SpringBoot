package com.fitnesstracker.fitness.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class ExerciseLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String exerciseName;
    private int sets;
    private int reps;
    private int caloriesBurned;
    private LocalDate date;

    public ExerciseLog() {
    }

    public ExerciseLog(Long userId, String exerciseName, int sets, int reps, int caloriesBurned, LocalDate date) {
        this.userId = userId;
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.caloriesBurned = caloriesBurned;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public void setExerciseName(String exerciseName) {
        this.exerciseName = exerciseName;
    }

    public int getSets() {
        return sets;
    }

    public void setSets(int sets) {
        this.sets = sets;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
