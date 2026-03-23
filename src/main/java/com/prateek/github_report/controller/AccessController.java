package com.prateek.github_report.controller;

import com.prateek.github_report.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AccessController {

    private final ReportService reportService;

    public AccessController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/access-report")
    public Map<String, List<String>> getReport(@RequestParam String org) {
        return reportService.generateReport(org);
    }
}