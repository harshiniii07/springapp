package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AnalyticsController {

    @GetMapping("/analytics/dashboard")
    public Map<String, Object> getDashboardData(@RequestParam(required = false) String role) {
        Map<String, Object> data = new HashMap<>();
        
        if ("student".equals(role)) {
            data.put("enrolledCourses", 5);
            data.put("completedFeedback", 12);
            data.put("averageRating", 4.2);
        } else if ("instructor".equals(role)) {
            data.put("totalCourses", 3);
            data.put("totalStudents", 85);
            data.put("averageRating", 4.5);
        } else {
            data.put("totalStudents", 150);
            data.put("totalInstructors", 25);
            data.put("totalCourses", 50);
            data.put("totalFeedback", 1250);
        }
        
        return data;
    }

    @GetMapping("/analytics/reports")
    public Map<String, Object> getReports() {
        Map<String, Object> reports = new HashMap<>();
        reports.put("satisfactionReport", "85% satisfaction rate");
        reports.put("courseReport", "Top rated course: Computer Science 101");
        reports.put("trendReport", "Feedback submissions increased by 15%");
        return reports;
    }

    @GetMapping("/analytics/trends")
    public Map<String, Object> getTrends() {
        Map<String, Object> trends = new HashMap<>();
        trends.put("monthlyFeedback", new int[]{45, 52, 48, 61, 55, 67});
        trends.put("satisfactionTrend", new double[]{4.1, 4.3, 4.2, 4.5, 4.4, 4.6});
        return trends;
    }

    @GetMapping("/analytics/satisfaction")
    public Map<String, Object> getSatisfactionMetrics() {
        Map<String, Object> metrics = new HashMap<>();
        metrics.put("overallSatisfaction", 4.3);
        metrics.put("coursesSatisfaction", 4.2);
        metrics.put("instructorSatisfaction", 4.5);
        metrics.put("facilitiesSatisfaction", 3.9);
        return metrics;
    }
}