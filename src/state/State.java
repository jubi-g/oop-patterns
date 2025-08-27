package state;

public interface State {
    void pay(Order ctx);
    void ship(Order ctx);
}
