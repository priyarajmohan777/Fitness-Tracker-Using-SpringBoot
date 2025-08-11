package com.fitnesstracker.fitness.controller;

import com.fitnesstracker.fitness.dto.WeeklyReportDTO;
import com.fitnesstracker.fitness.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/report")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/weekly/{userId}")
    public WeeklyReportDTO getWeeklyReport(@PathVariable Long userId) {
        return reportService.generateWeeklyReport(userId);
    }
}
