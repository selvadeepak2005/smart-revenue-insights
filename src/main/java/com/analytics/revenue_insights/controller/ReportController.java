package com.analytics.revenue_insights.controller;

import com.analytics.revenue_insights.service.ReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // AREA CSV
    @GetMapping("/area/csv")
    public ResponseEntity<byte[]> areaCsv() {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=area-revenue.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(reportService.generateAreaRevenueCsv().getBytes());
    }

    // MONTH CSV
    @GetMapping("/month/csv")
    public ResponseEntity<byte[]> monthCsv() {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=monthly-revenue.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(reportService.generateMonthlyRevenueCsv().getBytes());
    }

    // YEAR CSV
    @GetMapping("/year/csv")
    public ResponseEntity<byte[]> yearCsv() {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=yearly-revenue.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(reportService.generateYearlyRevenueCsv().getBytes());
    }

    // AREA PDF
    @GetMapping("/area/pdf")
    public ResponseEntity<byte[]> areaPdf() {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=area-revenue.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(reportService.generateAreaRevenuePdf());
    }
}
