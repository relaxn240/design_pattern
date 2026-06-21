package observer;

import java.util.ArrayList;
import java.util.List;

public class ConcreteObservable implements Observable{

    public List<Observer> observers;
    private int stockCount;
    public void setStockCount(int stockCount) {
        this.stockCount = stockCount;

        if(stockCount > 0) {
            notifyObserver();
        }
    }
    public ConcreteObservable(List<Observer> observers){
        this.observers = observers;
    }
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObserver() {
        List<Observer> copy = new ArrayList<>(observers);

        copy.forEach(observer -> {
            System.out.println(observer.notifyObserver("\"Product is now available\""));
            observers.remove(observer);
        });

    }
}
