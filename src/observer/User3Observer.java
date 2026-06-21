package observer;

public class User3Observer implements Observer{
    @Override
    public String notifyObserver(String msg) {
        return "User3 received: "+msg;
    }
}
