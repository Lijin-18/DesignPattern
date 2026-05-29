package FactoryPattern;

public class JsonExport implements ExportReport{
    @Override
    public void export() {
        System.out.println("exporting json data");
    }
}
