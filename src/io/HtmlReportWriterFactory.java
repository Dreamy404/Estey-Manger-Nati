package io;

public class HtmlReportWriterFactory extends ReportWriterFactory{

    @Override
    public ReportWriter createReportWriter() {
        return new HtmlReportWriter();
    }
    
}
