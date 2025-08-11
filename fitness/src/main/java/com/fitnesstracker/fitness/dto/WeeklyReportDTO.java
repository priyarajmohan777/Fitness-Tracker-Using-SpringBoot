package com.fitnesstracker.fitness.dto;
public class WeeklyReportDTO {

    private int totalCaloriesBurned;
    private int totalExercises;
    public WeeklyReportDTO() {}
    public WeeklyReportDTO(int totalCaloriesBurned, int totalExercises) {
        this.totalCaloriesBurned = totalCaloriesBurned;
        this.totalExercises = totalExercises;
    }

    public int getTotalCaloriesBurned() {
        return totalCaloriesBurned;
    }

    public int getTotalExercises() {
        return totalExercises;
    }

    public void setTotalCaloriesBurned(int totalCaloriesBurned) {
        this.totalCaloriesBurned = totalCaloriesBurned;
    }

    public void setTotalExercises(int totalExercises) {
        this.totalExercises = totalExercises;
    }
}
