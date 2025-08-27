package adapter;

import java.math.BigDecimal;

/**
 * A legacy API that we cannot change
 */
public final class LegacyBankApi {
    public void sendToAccount(String fromAccount, String toAccount, BigDecimal amount) {
        System.out.println("LegacyBank transfer " + amount + " from " + fromAccount + " to " + toAccount);
    }
}
