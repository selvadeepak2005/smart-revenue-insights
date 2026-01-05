package com.analytics.revenue_insights.repository;

import com.analytics.revenue_insights.entity.Sales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SalesRepository extends JpaRepository<Sales, Long> {


    // AREA
    @Query("""
        SELECT s.area, SUM(s.amount)
        FROM Sales s
        GROUP BY s.area
    """)
    List<Object[]> revenueByArea();
    @Query("""
    SELECT s.saleDate, SUM(s.amount)
    FROM Sales s
    GROUP BY s.saleDate
    ORDER BY s.saleDate
""")
    List<Object[]> revenueByDay();

    // MONTH
    @Query("""
        SELECT MONTH(s.saleDate), SUM(s.amount)
        FROM Sales s
        GROUP BY MONTH(s.saleDate)
        ORDER BY MONTH(s.saleDate)
    """)
    List<Object[]> revenueByMonth();

    // YEAR
    @Query("""
        SELECT YEAR(s.saleDate), SUM(s.amount)
        FROM Sales s
        GROUP BY YEAR(s.saleDate)
        ORDER BY YEAR(s.saleDate)
    """)
    List<Object[]> revenueByYear();
}
