package FactoryPattern;

public class JsonExportFactory extends ExportFactory{

    @Override
    protected ExportReport createReportModel() {
        return new JsonExport();
    }
}
