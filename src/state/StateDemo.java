package state;

/**
 * If state machine is needed
 */
public class StateDemo {
    public static void main(String[] args) {
        Order order = new Order();
        System.out.println(order);

        order.ship(); // cannot yet
        order.pay();  // moves to PAID
        order.ship(); // moves to SHIPPED
        order.pay();  // ignored
    }
}
