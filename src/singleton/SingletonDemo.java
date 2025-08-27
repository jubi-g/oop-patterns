package singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        Configuration c1 = Configuration.getInstance();
        Configuration c2 = Configuration.getInstance();

        // verify if they have the same instance
        System.out.println("c1 == c2 ? " + (c1 == c2));

        // c1 gets config and sets a new config
        System.out.println("Configured application name from c1: " + c1.getApplicationName());
        c1.setApplicationName("NewApplication");

        // c2 sees the same config c1 has set
        System.out.println("c2: " + c2.getApplicationName());
    }
}
