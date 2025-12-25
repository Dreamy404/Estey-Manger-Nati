package io.Formatter;

public interface Formatter {
    String header();
    String monthlySummaryStart();
    String monthlySummaryEnd();
    String monthlySummaryLineFormat();
    String categoryBreakdownStart();
    String categoryBreakdownEnd();
    String categoryBreakdownLineFormat();
    String grandTotalFormat();
    String recentEntriesStart();
    String recentEntriesEnd();
    String recentEntriesLineFormat();
    String footer();
    String bar(double value, double maxValue);
    String getFormat();
}
