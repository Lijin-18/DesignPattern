package FactoryPattern;

public class XmlExport implements ExportReport{
    @Override
    public void export() {
        System.out.println("exporting XML data");
    }
}
