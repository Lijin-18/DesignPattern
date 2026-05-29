package FactoryPattern;

public abstract class ExportFactory {
    public void generateReport(){
        ExportReport report = createReportModel();
        report.export();
    }
    abstract protected ExportReport createReportModel();
}
