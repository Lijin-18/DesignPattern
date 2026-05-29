package FactoryPattern;

public class XlsExportFactory extends ExportFactory{
    @Override
    protected ExportReport createReportModel() {
        return new XlsExport();
    }
}
