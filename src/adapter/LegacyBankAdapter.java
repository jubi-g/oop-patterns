package adapter;

import java.math.BigDecimal;

/**
 * Adapter: implements our PaymentGateway
 * but internally delegates to LegacyBankApi with the right mapping.
 */
public final class LegacyBankAdapter implements PaymentGateway {

    private final LegacyBankApi legacy;
    private final String merchantAccount = "MERCHANT";

    public LegacyBankAdapter(LegacyBankApi legacy) {
        this.legacy = legacy;
    }

    @Override
    public boolean deposit(String account, BigDecimal amount) {
        BigDecimal cents = amount.multiply(new BigDecimal(100)); // legacy expect cents so we wrap it here
        legacy.sendToAccount(account, merchantAccount, cents);
        return true;
    }

}
