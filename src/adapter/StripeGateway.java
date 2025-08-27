package adapter;

import java.math.BigDecimal;

public class StripeGateway implements PaymentGateway {
    @Override
    public boolean deposit(String account, BigDecimal amount) {
        System.out.println("Stripe charged " + amount + " to " + account);
        return true;
    }
}
