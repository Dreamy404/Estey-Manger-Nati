package io.Formatter;

import util.TextUtils;

public class TxtFormatter implements Formatter{

    @Override     
    public String header() {
        return "=====================================\n"+
               "       BUDGETBUDDY EXPENSE REPORT    \n"+
               "=====================================\n\n";
    }

    @Override
    public String monthlySummaryStart() {
        return "MONTHLY SUMMARY\n"
              +TextUtils.separator(60) + "\n";
    }

    @Override
    public String monthlySummaryEnd() {
        return "\n";
    }

    @Override
    public String monthlySummaryLineFormat() {
        return "%-10s : %12s\n";
    }

    @Override
    public String categoryBreakdownStart() {
        return "CATEGORY BREAKDOWN (All Time)\n"+
               TextUtils.separator(60) + "\n";
    }

    @Override
    public String categoryBreakdownEnd() {
        return "\n";
    }

    @Override
    public String categoryBreakdownLineFormat() {
        return "%-15s %12s  %s\n";
    }

    @Override
    public String grandTotalFormat() {
        String fromatStr=TextUtils.separator(60) + "\n"+"GRAND TOTAL: %s\n"+TextUtils.separator(60)+"\n";
        return fromatStr;
    }

    @Override
    public String recentEntriesStart() {
        return "\nRECENT ENTRIES (Last 10)\n"+
               TextUtils.separator(60) + "\n";

    }

    @Override
    public String recentEntriesEnd() {
        return "";
    }

    @Override
    public String footer() {
        return "";
    }
    @Override
    public String bar(double value, double maxValue) {
        return TextUtils.createBar(value, maxValue, 30);
    }

    @Override
    public String recentEntriesLineFormat() {
        return "%s  %-12s %10s  %s\n";
    }

    @Override
    public String getFormat() {
        return "Text";
    }
    
}
