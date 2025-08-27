package adapter;

import java.math.BigDecimal;

/**
 * Adapter  -> make X look like Y
 *          -> wrap an existing API so it matches the interface you expect
 */
public class AdapterDemo {
    public static void main(String[] args) {
        PaymentGateway stripe = new StripeGateway();
        stripe.deposit("account1", new BigDecimal(50));

        PaymentGateway legacy = new LegacyBankAdapter(new LegacyBankApi());
        legacy.deposit("account2", new BigDecimal(75));
    }
}
