import java.util.List;

public class Q7ShapeAreaCalculator {
    static abstract class Shape {
        final String name;
        Shape(String name) { this.name = name; }
        abstract double area(); // No meaningful generic Shape area exists.
    }
    static class Circle extends Shape {
        double radius;
        Circle(double radius) { super("Circle"); this.radius = radius; }
        @Override double area() { return Math.PI * radius * radius; }
    }
    static class Rectangle extends Shape {
        double width, height;
        Rectangle(double width, double height) { super("Rectangle"); this.width = width; this.height = height; }
        @Override double area() { return width * height; }
    }
    static class Triangle extends Shape {
        double base, height;
        Triangle(double base, double height) { super("Triangle"); this.base = base; this.height = height; }
        @Override double area() { return base * height / 2; }
    }
    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Circle(3), new Rectangle(5, 8), new Triangle(6, 4));
        Shape largest = shapes.get(0);
        for (Shape shape : shapes) {
            System.out.printf("%s: %.2f%n", shape.name, shape.area());
            if (shape.area() > largest.area()) largest = shape;
        }
        System.out.printf("Largest: %s (%.2f)%n", largest.name, largest.area());
    }
}
