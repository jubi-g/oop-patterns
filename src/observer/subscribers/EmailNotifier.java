package observer.subscribers;

import observer.BankAccount;
import observer.Observer;

public class EmailNotifier implements Observer {
    private final String email;

    public EmailNotifier(String email) {
        this.email = email;
    }

    @Override
    public void onUpdate(BankAccount account, String event) {
        System.out.println("Email to " + email + ": " + event +
                " | Account=" + account.getAccountNumber() +
                " | Balance=" + account.getBalance());
    }
}
