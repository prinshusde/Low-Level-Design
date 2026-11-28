package badDesign;

public class Main {
    static void main(String[] args) {



        DocumentPrintService docs = new DocumentPrintService(new BasicPrinter());

        docs.printDocument("Hello");
    }
}
