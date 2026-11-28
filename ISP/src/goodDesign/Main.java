package goodDesign;

public class Main {
    static void main(String[] args) {
        Printable printer = new BasicPrint();

        DocumentPrintService service = new DocumentPrintService(printer);

        service.printDocument("INVOICE-101");
    }
}
