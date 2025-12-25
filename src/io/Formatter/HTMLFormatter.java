package io.Formatter;

public class HTMLFormatter implements Formatter{
    public String header(){
        return "<!DOCTYPE html>\n"+
               "<html>\n<head>\n"+
               "<title>BudgetBuddy Expense Report</title>\n"+
               "<style>\n"+
               "body { font-family: Arial, sans-serif; margin: 20px; }\n"+
               "h1 { color: #333; }\n"+
               "table { border-collapse: collapse; width: 100%; margin-bottom: 20px; }\n"+
               "th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n"+
               "th { background-color: #4CAF50; color: white; }\n"+
               ".bar { background-color: #4CAF50; height: 20px; display: inline-block; }\n"+
               ".total { font-weight: bold; font-size: 1.2em; color: #4CAF50; }\n"+
               "</style>\n"+
               "</head>\n<body>\n"+
               "<h1>BudgetBuddy Expense Report</h1>\n";
    }

    public String monthlySummaryStart(){
        return "<h2>Monthly Summary</h2>\n"+
               "<table>\n"+
               "<tr><th>Month</th><th>Total Amount</th></tr>\n";
    }

    public String monthlySummaryEnd(){
        return "</table>\n";
    }

    public String monthlySummaryLineFormat(){
        return "<tr><td>%s</td><td>%s</td></tr>\n";
    }

    public String categoryBreakdownStart(){
        return "<h2>Category Breakdown (All Time)</h2>\n"+
               "<table>\n"+
               "<tr><th>Category</th><th>Total Amount</th><th>Visual</th></tr>\n";
    }

    public String categoryBreakdownEnd(){
        return "</table>\n";
    }

    public String categoryBreakdownLineFormat(){
        return "<tr><td>%s</td><td>%s</td><td>%s</td></tr>\n";
    }

    public String grandTotalFormat(){
        return "<p class=\"total\">Grand Total: %s</p>\n";
    }

    public String recentEntriesStart(){
        return "<h2>Recent Entries (Last 10)</h2>\n"+
               "<table>\n"+
               "<tr><th>Date</th><th>Category</th><th>Amount</th><th>Notes</th></tr>\n";
    }

    public String recentEntriesLineFormat(){
        return "<tr><td>%s</td><td>%s</td><td>%s</td><td>%s</td></tr>\n";
    }

    public String recentEntriesEnd(){
        return "</table>\n";
    }

    public String footer(){
        return "</body>\n</html>\n";
    }

    public String bar(double value, double maxValue){
        int barWidth = (int) Math.round((value * 200) / maxValue);
        return String.format("<div class=\"bar\" style=\"width: %dpx;\"></div>", barWidth);
    }

    @Override
    public String getFormat() {
        return "HTML";
    }
}
