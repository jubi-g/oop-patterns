package decorator;

/**
 * Primary purpose of a "decorator" is to add functionality to an object
 * in a way that it is visible and can be stacked
 */
public class DecoratorDemo {
    public static void main(String[] args) {
        Printer base = new ConsolePrinter();
        Printer logged = new LoggingPrinter(base);

        logged.print("Hello, world!");
    }
}
