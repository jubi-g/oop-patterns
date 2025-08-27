package state.states;

import state.Order;
import state.State;

public class Shipped implements State {
    @Override
    public void pay(Order ctx) {
        System.out.println("Already shipped, no further payment");
    }

    @Override
    public void ship(Order ctx) {
        System.out.println("Already shipped");
    }
}
