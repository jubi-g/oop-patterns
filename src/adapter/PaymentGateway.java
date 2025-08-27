package adapter;

import java.math.BigDecimal;

public interface PaymentGateway {
    boolean deposit (String account, BigDecimal amount);
}
