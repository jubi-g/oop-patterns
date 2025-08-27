package strategy.shapes;

import strategy.Shape;

public class Square implements Shape {

    private final double side;

    public Square(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("side must be > 0");
        }
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double circumference() {
        return 4 * side;
    }

    @Override
    public String toString() {
        return "Square{" +
                "side=" + side +
                '}';
    }

}
