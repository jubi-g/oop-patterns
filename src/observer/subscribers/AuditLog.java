package observer.subscribers;

import observer.BankAccount;
import observer.Observer;

public class AuditLog implements Observer {
    @Override
    public void onUpdate(BankAccount account, String event) {
        System.out.println("[AUDIT] " + event +
                " for account " + account.getAccountNumber() +
                " (balance=" + account.getBalance() + ")");
        System.out.println();
    }
}
