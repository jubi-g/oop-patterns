package decorator;

public class LoggingPrinter implements Printer {
    private final Printer base;

    public LoggingPrinter(Printer base) {
        this.base = base;
    }

    @Override
    public void print(String msg) {
        System.out.println("[DECORATOR][LOGGING] you are about to print: " + msg);
        base.print(msg);
    }
}
