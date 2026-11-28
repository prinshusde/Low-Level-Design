package badDesign;

public class BasicPrinter implements OfficeMachine{

    public void print(String document){
        System.out.println("Printing: " + document);
    }

    public void scan(){
        throw new UnsupportedOperationException("Scanning not supported");
    }

    public void fax(String document){
        throw new UnsupportedOperationException("Scanning not supported");
    }
}
