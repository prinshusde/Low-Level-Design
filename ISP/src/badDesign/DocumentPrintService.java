package badDesign;

public class DocumentPrintService {
    OfficeMachine machine;
    public DocumentPrintService(OfficeMachine machine){
        this.machine=machine;
    }

    public void printDocument(String document) {
        machine.print(document);
    }
}
