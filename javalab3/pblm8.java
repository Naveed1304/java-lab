import java.util.Arrays;
import java.util.Comparator;

abstract class Shape {

    abstract double area();

    abstract double perimeter();

    boolean compareArea(Shape s) {
        return this.area() > s.area();
    }

    boolean compareArea(double a) {
        return this.area() > a;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }

    Circle() {
        radius = 1;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    Rectangle(double side) {
        length = side;
        breadth = side;
    }

    @Override
    double area() {
        return length * breadth;
    }

    @Override
    double perimeter() {
        return 2 * (length + breadth);
    }
}

class Triangle extends Shape {
    double a, b, c;

    Triangle(double x, double y, double z) {
        a = x;
        b = y;
        c = z;
    }

    @Override
    double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }

    @Override
    double perimeter() {
        return a + b + c;
    }
}

public class pblm8 {
    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 4, 5)
        };

        Arrays.sort(shapes,
            Comparator.comparingDouble(Shape::area).reversed()
        );

        System.out.println("Shapes in Descending Order:");

        for (Shape s : shapes) {
            System.out.println("Area: " + s.area());
            System.out.println("Perimeter: " + s.perimeter());
            System.out.println();
        }

        System.out.println(
            "Circle Area Greater Than 50: " +
            shapes[0].compareArea(50)
        );

        System.out.println(
            "First Shape Greater Than Second: " +
            shapes[0].compareArea(shapes[1])
        );
    }
}

