package goodDesign;

public class BasicPrint implements Printable{

    public void print(String document){
        System.out.println("Printing: " + document);
    }
}
