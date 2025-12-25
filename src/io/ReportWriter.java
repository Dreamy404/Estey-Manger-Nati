package io;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import io.Formatter.Formatter;
import model.Expense;
import service.ExpenseRepository;
import service.Summarizer;

public class ReportWriter {
    protected final DateTimeFormatter dateFormatter;
    protected final DateTimeFormatter monthFormatter;
    private Formatter formatter;

    public ReportWriter(Formatter formatter){
        this.formatter=formatter;
        this.dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.monthFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
    }
    
    public void writeReport(String filePath, ExpenseRepository repository)throws IOException{
        List<Expense> allExpenses = repository.findAll();
        Summarizer summarizer = new Summarizer(allExpenses);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writeHeader(writer);
            writeMonthlySummary(writer, summarizer);
            writeCategoryBreakdown(writer, summarizer);
            writeGrandTotal(writer, summarizer);
            writeRecentEntries(writer, allExpenses);
            writeHtmlFooter(writer);
        }

        System.out.println(formatter.getFormat()+" report written to: " + filePath);
    }
    
    protected final String formatDate(LocalDate date) {
        return date.format(dateFormatter);
    }

    protected final String formatMonth(YearMonth month) {
        return month.format(monthFormatter);
    }

    protected final String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }

    private void writeHeader(BufferedWriter writer) throws IOException {
        writer.write(formatter.header());
    }

    private void writeMonthlySummary(BufferedWriter writer, Summarizer summarizer) throws IOException {
        writer.write(formatter.monthlySummaryStart());

        Map<YearMonth, Double> monthlyTotals = summarizer.monthlyTotals();
        for (Map.Entry<YearMonth, Double> entry : monthlyTotals.entrySet()) {
            String monthStr = formatMonth(entry.getKey());
            String amountStr = formatAmount(entry.getValue());
            writer.write(String.format(formatter.monthlySummaryLineFormat(), monthStr, amountStr));
        }
        writer.write(formatter.monthlySummaryEnd());
    }

    private void writeCategoryBreakdown(BufferedWriter writer, Summarizer summarizer) throws IOException {
        writer.write(formatter.categoryBreakdownStart());
        
        Map<String, Double> categoryTotals = summarizer.categoryTotals(null);
        double maxAmount = categoryTotals.values().stream()
                .max(Double::compareTo)
                .orElse(1.0);

        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            String category = entry.getKey();
            double amount = entry.getValue();
            String amountStr = formatAmount(amount);
            String barHtml = formatter.bar(amount, maxAmount);
            writer.write(String.format(formatter.categoryBreakdownLineFormat(),
                    category, amountStr, barHtml));
        }
        writer.write(formatter.categoryBreakdownEnd());
    }

    private void writeGrandTotal(BufferedWriter writer, Summarizer summarizer) throws IOException {
        writer.write(String.format(formatter.grandTotalFormat(),
                formatAmount(summarizer.grandTotal())));
    }

    private void writeRecentEntries(BufferedWriter writer, List<Expense> expenses) throws IOException {
        writer.write(formatter.recentEntriesStart());

        int count = 0;
        for (int i = expenses.size() - 1; i >= 0 && count < 10; i--, count++) {
            Expense exp = expenses.get(i);
            String dateStr = formatDate(exp.getDate());
            writer.write(String.format(formatter.recentEntriesLineFormat(),
                    dateStr,
                    exp.getCategory(),
                    formatAmount(exp.getAmount()),
                    exp.getNotes()));
        }
        writer.write(formatter.recentEntriesEnd());
    }

    private void writeHtmlFooter(BufferedWriter writer) throws IOException {
        writer.write(formatter.footer());
    }
}
