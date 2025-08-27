package observer;

import observer.subscribers.AuditLog;
import observer.subscribers.EmailNotifier;
import observer.subscribers.SmsNotifier;

import java.math.BigDecimal;

/**
 *
 */
public class ObserverDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("12345", new BigDecimal(100));
        acc.subscribe(new SmsNotifier("+31222222"));
        acc.subscribe(new EmailNotifier("user@example.com"));
        acc.subscribe(new AuditLog());

        acc.deposit(new BigDecimal(50));
        acc.withdraw(new BigDecimal(200));
        acc.withdraw(new BigDecimal(30));
    }
}
