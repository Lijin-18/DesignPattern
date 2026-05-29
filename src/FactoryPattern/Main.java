package FactoryPattern;

public class Main{
    static void main() {
        ExportFactory report = new JsonExportFactory();
        report.generateReport();
    }
}