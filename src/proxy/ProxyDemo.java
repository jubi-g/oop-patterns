package proxy;

/**
 * Primary purpose of a "proxy" is about controlling access to an object
 */
public class ProxyDemo {
    public static void main(String[] args) {
        Printer p1 = new SecurePrinterProxy(new ConsolePrinter(), "secret");
        Printer p2 = new SecurePrinterProxy(new ConsolePrinter(), "wrong");

        System.out.println("Trying to print p1...");
        p1.print("Printed message");
        System.out.println("Trying to print p2...");
        p2.print("This will be blocked");
    }
}
