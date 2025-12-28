enum Shape {
    SQUARE,
    RECTANGLE,
    CIRCLE,
    TRAPEZOID,
    RHOMBUS,
    TRIANGLE,
    OVAL,
    HEXAGON
}

public class ShapeEnumeration {
    public static void main(String[] args) {
        System.out.println("Shape Enum Constants:");
        System.out.println("====================================");
        System.out.printf("%-15s %-20s %-15s%n", "Constant", "Initial Value", "Ordinal Value");
        System.out.println("====================================");

        for (Shape shape : Shape.values()) {
            System.out.printf("%-15s %-20s %-15d%n",
                    shape.name(),
                    shape.toString(),
                    shape.ordinal());
        }

        System.out.println("====================================");
        System.out.println("\nTotal number of shapes: " + Shape.values().length);
    }
}
