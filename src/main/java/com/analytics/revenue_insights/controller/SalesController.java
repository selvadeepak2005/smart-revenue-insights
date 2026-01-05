package com.analytics.revenue_insights.controller;

import com.analytics.revenue_insights.service.SalesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SalesController {

    private final SalesService salesService;

    public SalesController(SalesService salesService) {
        this.salesService = salesService;
    }

    // -------- AREA WISE ----------
    @GetMapping("/area")
    public List<Object[]> revenueByArea() {
        return salesService.getRevenueByArea();
    }

    // -------- MONTH WISE ----------
    @GetMapping("/month")
    public List<Object[]> revenueByMonth() {
        return salesService.getRevenueByMonth();
    }

    // -------- YEAR WISE ----------
    @GetMapping("/year")
    public List<Object[]> revenueByYear() {
        return salesService.getRevenueByYear();
    }
}
