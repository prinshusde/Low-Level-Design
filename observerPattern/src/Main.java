import observer.AppSubscriber;
import observer.EmailSubscriber;
import observer.Observer;
import observer.SMSSubscriber;
import subject.Product;

public class Main {
    static void main(String[] args) {
        Product iPhone = new Product("Iphone");

        Observer a = new EmailSubscriber("abc@gmail.com");
        Observer b = new SMSSubscriber("123456");
        Observer c = new AppSubscriber("hello");

        iPhone.subscribe(a);
        iPhone.subscribe(b);
        iPhone.subscribe(c);

        System.out.println("-- FIrst restock ---");
        iPhone.setInStock(true);


        System.out.println("-- Already in restock ---");
        iPhone.setInStock(true);

        System.out.println("-- b subscribes ---");
        iPhone.unSubscribe(b);
        iPhone.setInStock(false);

        System.out.println("-- Second restock ---");
        iPhone.setInStock(true);
    }
}
