package com.analytics.revenue_insights.service;

import com.analytics.revenue_insights.repository.SalesRepository;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ReportService {

    private final SalesRepository salesRepository;

    public ReportService(SalesRepository salesRepository) {
        this.salesRepository = salesRepository;
    }

    // ================= AREA =================
    public String generateAreaRevenueCsv() {
        StringBuilder sb = new StringBuilder();
        sb.append("Area,Total Revenue\n");

        List<Object[]> data = salesRepository.revenueByArea();
        for (Object[] row : data) {
            sb.append(row[0]).append(",").append(row[1]).append("\n");
        }
        return sb.toString();
    }

    public byte[] generateAreaRevenuePdf() {
        return generatePdf("Area-wise Revenue Report",
                new String[]{"Area", "Revenue"},
                salesRepository.revenueByArea());
    }

    // ================= MONTH =================
    public String generateMonthlyRevenueCsv() {
        StringBuilder sb = new StringBuilder();
        sb.append("Month,Total Revenue\n");

        List<Object[]> data = salesRepository.revenueByMonth();
        for (Object[] row : data) {
            sb.append(row[0]).append(",").append(row[1]).append("\n");
        }
        return sb.toString();
    }

    public byte[] generateMonthlyRevenuePdf() {
        return generatePdf("Monthly Revenue Report",
                new String[]{"Month", "Revenue"},
                salesRepository.revenueByMonth());
    }

    // ================= YEAR =================
    public String generateYearlyRevenueCsv() {
        StringBuilder sb = new StringBuilder();
        sb.append("Year,Total Revenue\n");

        List<Object[]> data = salesRepository.revenueByYear();
        for (Object[] row : data) {
            sb.append(row[0]).append(",").append(row[1]).append("\n");
        }
        return sb.toString();
    }

    public byte[] generateYearlyRevenuePdf() {
        return generatePdf("Yearly Revenue Report",
                new String[]{"Year", "Revenue"},
                salesRepository.revenueByYear());
    }

    // ================= COMMON PDF =================
    private byte[] generatePdf(String title, String[] headers, List<Object[]> data) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            Document document = new Document();
            PdfWriter.getInstance(document, out);
            document.open();

            document.add(new Paragraph(title,
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18)));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(headers.length);
            for (String h : headers) table.addCell(h);

            for (Object[] row : data) {
                for (Object col : row) {
                    table.addCell(String.valueOf(col));
                }
            }

            document.add(table);
            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return out.toByteArray();
    }
}
