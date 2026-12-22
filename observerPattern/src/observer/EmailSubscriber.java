package observer;

import subject.Product;

public class EmailSubscriber implements Observer{

    private final String email;

    public EmailSubscriber(String email){
        this.email=email;
    }

    public void update(Product p){
        System.out.println("Email sent to: "+ email + p.getName() + "back in stock");
    }
}
