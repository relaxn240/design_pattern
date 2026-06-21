package observer;

public class User1Observer implements Observer{
    @Override
    public String notifyObserver(String msg) {
        return  "User1 received: "+msg;
    }

}
