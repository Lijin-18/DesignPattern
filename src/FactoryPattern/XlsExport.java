package FactoryPattern;

public class XlsExport implements ExportReport{
    @Override
    public void export() {
        System.out.println("exporting Excel report");
    }
}
