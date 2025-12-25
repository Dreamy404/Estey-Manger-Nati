package io;

public class TxtReportWriterFactory extends ReportWriterFactory{

    @Override
    public ReportWriter createReportWriter() {
        return new TxtReportWriter();
    }
    
}
