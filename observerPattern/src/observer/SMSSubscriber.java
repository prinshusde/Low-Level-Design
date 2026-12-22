package observer;

import subject.Product;

public class SMSSubscriber implements Observer{
    private final String phone;

    public SMSSubscriber(String phone){
        this.phone=phone;
    }

    public void update(Product p){
        System.out.println("SMS sent to: "+ phone + p.getName() + "back in stock");
    }
}
