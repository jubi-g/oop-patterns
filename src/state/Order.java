package state;

import state.states.Pending;

public final class Order {
    private State state = new Pending(); // initial

    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void setState(State state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Order={" + state + "}";
    }
}
