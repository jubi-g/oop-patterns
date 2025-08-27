package state.states;

import state.Order;
import state.State;

public class Paid implements State {
    @Override
    public void pay(Order ctx) {
        System.out.println("Already paid");
    }

    @Override
    public void ship(Order ctx) {
        System.out.println("Order shipped!");
        ctx.setState(new Shipped());
    }
}
