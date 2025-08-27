package observer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public final class BankAccount implements Subject {
    private BigDecimal accountBalance;
    private final String accountNumber;
    private final List<Observer> observers = new ArrayList<>();

    public BankAccount(String accountNumber, BigDecimal initialBalance) {
        this.accountNumber = accountNumber;
        this.accountBalance = initialBalance;
    }

    public synchronized void deposit(BigDecimal amount) {
        accountBalance = accountBalance.add(amount);
        notifyObservers("Deposited " + amount);
    }

    public synchronized void withdraw(BigDecimal amount) {
        if (amount.compareTo(accountBalance) > 0) { // amount is greater than balance
            notifyObservers("Withdrawal of " + amount + " failed (insufficient funds)");
        } else {
            accountBalance = accountBalance.subtract(amount);
            notifyObservers("Withdrew " + amount + "; Account balance: " + accountBalance);
        }
    }

    public BigDecimal getBalance() { return accountBalance; }
    public String getAccountNumber() { return accountNumber; }

    @Override
    public void subscribe(Observer o) {
        observers.add(o);
    }

    @Override
    public void unsubscribe(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(String event) {
        for (Observer o : observers) {
            o.onUpdate(this, event);
        }
    }
}