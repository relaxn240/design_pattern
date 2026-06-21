package observer;

import java.util.ArrayList;
import java.util.List;

public class ObserverDesign {
    public static void main(String[] args) {

        List<Observer> observerList = new ArrayList<>();
        observerList.add(new User1Observer());
        observerList.add(new User2Observer());
        ConcreteObservable observable = new ConcreteObservable(observerList);
        observable.addObserver(new User3Observer());
        observable.setStockCount(10);
    }
}
