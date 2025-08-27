package strategy;

import strategy.shapes.Circle;
import strategy.shapes.Rectangle;
import strategy.shapes.Square;

public final class ShapeFactory {

    public Shape create(ShapeType type, double... params) {
        return switch (type) {
            case CIRCLE -> {
                requireParams(type, params, 1);
                yield new Circle(params[0]);
            }
            case RECTANGLE -> {
                requireParams(type, params, 2);
                yield new Rectangle(params[0], params[1]);
            }
            case SQUARE -> {
                requireParams(type, params, 1);
                yield new Square(params[0]);
            }
            default -> throw new IllegalArgumentException("Unsupported shape: " + type);
        };
    }

    private static void requireParams(ShapeType type, double[] params, int expected) {
        if (params == null || params.length != expected) {
            throw new IllegalArgumentException(type + " expects " + expected + " parameter(s)");
        }
    }

}
