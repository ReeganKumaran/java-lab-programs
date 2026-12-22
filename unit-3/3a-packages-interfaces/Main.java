import shapes.Circle;
import shapes.Rectangle;
import shapes.Shape;

public class Main {
    public static void main(String[] args) {
        try {
            Shape circle = new Circle(5);
            System.out.println("Circle:");
            printDetails(circle);

            Shape rectangle = new Rectangle(4, 7);
            System.out.println("\nRectangle:");
            printDetails(rectangle);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Works for any class that implements the Shape interface
    static void printDetails(Shape shape) {
        System.out.printf("Area: %.2f%n", shape.area());
        System.out.printf("Perimeter: %.2f%n", shape.perimeter());
    }
}
