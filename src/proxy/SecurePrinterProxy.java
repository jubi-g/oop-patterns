package proxy;

public class SecurePrinterProxy implements Printer {
    private final Printer real;
    private final String password;

    public SecurePrinterProxy(Printer real, String password) {
        this.real = real;
        this.password = password;
    }

    @Override
    public void print(String msg) {
        if ("secret".equals(password)) {
            real.print(msg);
        } else {
            System.out.println("Access denied!");
        }
    }
}
