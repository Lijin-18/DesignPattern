package FactoryPattern;

public class XmlExportFactory extends ExportFactory{
    @Override
    protected ExportReport createReportModel() {
        return new XmlExport();
    }
}
