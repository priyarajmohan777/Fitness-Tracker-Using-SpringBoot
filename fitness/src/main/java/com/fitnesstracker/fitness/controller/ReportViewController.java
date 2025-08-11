package com.fitnesstracker.fitness.controller;

import com.fitnesstracker.fitness.dto.WeeklyReportDTO;
import com.fitnesstracker.fitness.service.ReportService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ReportViewController {

    private final ReportService reportService;

    public ReportViewController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/reportForm")
    public String showReportForm(@RequestParam(required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", error);
        }
        return "weeklyReport";
    }

    @GetMapping("/report")
    public String viewReport(@RequestParam(required = false) Long userId, Model model) {
        if (userId == null) {
            return "redirect:/reportForm?error=User ID is required";
        }

        WeeklyReportDTO report = reportService.generateWeeklyReport(userId);

        if (report == null) {
            model.addAttribute("report", null);
        } else {
            model.addAttribute("report", report);
        }

        return "reportView";
    }
}
