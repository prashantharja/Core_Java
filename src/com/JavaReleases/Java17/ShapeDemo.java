package com.JavaReleases.Java17;


sealed interface Shape permits Circle, Rectangle, Triangle, Square {}

record Circle(double radius) implements Shape {}
record Rectangle(double width, double height) implements Shape {}
record Triangle(double base, double height) implements Shape {}
record Square(double side) implements Shape {}

public class ShapeDemo {

    static double area(Shape s) {
        // TODO: pattern-matching switch, no default
        return switch (s) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.width() * r.height();
            case Triangle t -> 0.5 * t.base() * t.height();
            case Square sq -> sq.side() * sq.side();
        };
    }

    public static void main(String[] args) {
        System.out.println(area(new Circle(2)));                 // 12.566...
        System.out.println(area(new Rectangle(3, 4)));    // 12.0
        System.out.println(area(new Triangle(6, 5)));     // 15.0
        System.out.println(area(new Square(2)));                // 4.0
    }
}

