package state.states;

import state.Order;
import state.State;

public class Pending implements State {
    @Override
    public void pay(Order ctx) {
        System.out.println("Payment accepted → order is now PAID");
        ctx.setState(new Paid());
    }

    @Override
    public void ship(Order ctx) {
        System.out.println("Cannot ship before payment");
    }
}
