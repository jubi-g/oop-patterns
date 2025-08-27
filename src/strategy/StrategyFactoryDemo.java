package strategy;

/**
 * Strategy -> Swap algorithm on runtime; Use when there is a long if-else or switch of "types"
 * Factory  -> Centralized creation; Use when construction for each type varies and needs validation
 */
public class StrategyFactoryDemo {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();

        Shape c = factory.create(ShapeType.CIRCLE, 5);
        Shape r = factory.create(ShapeType.RECTANGLE, 4, 3);
        Shape s = factory.create(ShapeType.SQUARE, 2);

        print(c);
        print(r);
        print(s);
    }

    private static void print(Shape shape) {
        System.out.printf("%s -> area=%.4f, circumference=%.4f%n",
                shape, shape.area(), shape.circumference());
    }
}
