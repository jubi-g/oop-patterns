package observer.subscribers;

import observer.BankAccount;
import observer.Observer;

public class SmsNotifier implements Observer {
    private final String phone;

    public SmsNotifier(String phone) {
        this.phone = phone;
    }

    @Override
    public void onUpdate(BankAccount account, String event) {
        System.out.println("SMS to " + phone + ": " + event +
                " | Account=" + account.getAccountNumber() +
                " | Balance=" + account.getBalance());
    }
}
