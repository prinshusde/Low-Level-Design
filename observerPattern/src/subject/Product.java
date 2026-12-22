package subject;

import observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class Product implements Observable{

    private final String name;
    private boolean inStock;
    private final List<Observer> observers = new ArrayList<>();

    public Product(String name){
        this.name=name;
        this.inStock=false;
    }

    public void subscribe(Observer o){
        if(!observers.contains(o)){
            observers.add(o);
        }
    }


    public void unSubscribe(Observer o){
        observers.remove(o);
    }

    @Override
    public void notifyObserver() {
        for(Observer onserver:observers){
            onserver.update(this);
        }
    }

    public void setInStock(boolean inStock){
        boolean wasInStock = this.inStock;

        this.inStock = inStock;

        if(!wasInStock && inStock){
            notifyObserver();
        }
    }

    public String getName(){
        return name;
    }

    public boolean isInStock(){
        return inStock;

    }
}
