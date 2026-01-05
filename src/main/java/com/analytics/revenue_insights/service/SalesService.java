package com.analytics.revenue_insights.service;

import com.analytics.revenue_insights.repository.SalesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalesService {

    private final SalesRepository salesRepository;

    public SalesService(SalesRepository salesRepository) {
        this.salesRepository = salesRepository;
    }

    // -------- AREA WISE ----------
    public List<Object[]> getRevenueByArea() {
        return salesRepository.revenueByArea();
    }

    // -------- MONTH WISE ----------
    public List<Object[]> getRevenueByMonth() {
        return salesRepository.revenueByMonth();
    }

    // -------- YEAR WISE ----------
    public List<Object[]> getRevenueByYear() {
        return salesRepository.revenueByYear();
    }
}
