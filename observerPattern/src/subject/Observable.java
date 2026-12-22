package subject;

import observer.Observer;

public interface Observable {
        void subscribe(Observer o);
    void unSubscribe(Observer o);
    void notifyObserver();
}
