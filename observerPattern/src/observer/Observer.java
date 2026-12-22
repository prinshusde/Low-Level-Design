package observer;

import subject.Observable;
import subject.Product;

public interface Observer {
    public void update(Product p);
}
