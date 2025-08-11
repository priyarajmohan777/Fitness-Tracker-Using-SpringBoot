package com.fitnesstracker.fitness.service;

import com.fitnesstracker.fitness.dto.WeeklyReportDTO;
import com.fitnesstracker.fitness.model.ExerciseLog;
import com.fitnesstracker.fitness.repository.ExerciseLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReportService {

    private final ExerciseLogRepository exerciseLogRepository;

    public ReportService(ExerciseLogRepository exerciseLogRepository) {
        this.exerciseLogRepository = exerciseLogRepository;
    }

    public WeeklyReportDTO generateWeeklyReport(Long userId) {
        LocalDate today = LocalDate.now();
        LocalDate oneWeekAgo = today.minusDays(7);

        List<ExerciseLog> logs = exerciseLogRepository.findByUserIdAndDateBetween(userId, oneWeekAgo, today);

        int totalCalories = logs.stream().mapToInt(ExerciseLog::getCaloriesBurned).sum();
        int totalExercises = logs.size();

        return new WeeklyReportDTO(totalCalories, totalExercises);
    }
}
