package observer;

public interface Observer {
    void onUpdate(BankAccount account, String event);
}
