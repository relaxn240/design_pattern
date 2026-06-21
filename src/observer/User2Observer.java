package observer;

public class User2Observer implements Observer{
    @Override
    public String notifyObserver(String msg) {
        return "User2 received: "+msg;
    }
}
