package observer;

import subject.Product;

public class AppSubscriber implements Observer{
    private final String username;

    public AppSubscriber(String username){
        this.username=username;
    }

    public void update(Product p){
        System.out.println("App sent to: "+ username + p.getName() + "back in stock");
    }
}
