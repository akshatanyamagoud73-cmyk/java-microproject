
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

// Abstract parent class
abstract class Shape {

    public abstract double area();

    @Override
    public boolean equals(Object obj) {
        return this == obj ||
                (obj != null && getClass() == obj.getClass());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " [Area = " + String.format("%.2f", area()) + "]";
    }
}

// Circle class
class Circle extends Shape {

    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        Circle c = (Circle) obj;
        return Double.compare(radius, c.radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), radius);
    }

    @Override
    public String toString() {
        return "Circle [Radius = " + radius
                + ", Area = " + String.format("%.2f", area()) + "]";
    }
}

// Rectangle class
class Rectangle extends Shape {

    private final double length;
    private final double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        Rectangle r = (Rectangle) obj;

        return Double.compare(length, r.length) == 0
                && Double.compare(width, r.width) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), length, width);
    }

    @Override
    public String toString() {
        return "Rectangle [Length = " + length
                + ", Width = " + width
                + ", Area = " + String.format("%.2f", area()) + "]";
    }
}

// Triangle class
class Triangle extends Shape {

    private final double base;
    private final double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        Triangle t = (Triangle) obj;

        return Double.compare(base, t.base) == 0
                && Double.compare(height, t.height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), base, height);
    }

    @Override
    public String toString() {
        return "Triangle [Base = " + base
                + ", Height = " + height
                + ", Area = " + String.format("%.2f", area()) + "]";
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        // Creating an array of shapes
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(4, 5),
            new Triangle(6, 4),
            new Circle(2),
            new Rectangle(3, 4)
        };

        // Display before sorting
        System.out.println("Shapes Before Sorting:");

        for (Shape s : shapes) {
            System.out.println(s);
        }

        // Sorting shapes by area
        Arrays.sort(shapes,
                Comparator.comparingDouble(Shape::area));

        // Display after sorting
        System.out.println("\nShapes After Sorting:");

        for (Shape s : shapes) {
            System.out.println(s);
        }

        // Testing equals() method
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(5);
        Circle c3 = new Circle(4);

        Rectangle r1 = new Rectangle(5, 5);

        System.out.println("\nEquality Checking:");

        System.out.println("c1 equals c2: " + c1.equals(c2));
        System.out.println("c1 equals c3: " + c1.equals(c3));
        System.out.println("c1 equals r1: " + c1.equals(r1));
    }
}


/*OUTPUT

Shapes Before Sorting:
Circle [Radius = 3.0, Area = 28.27]
Rectangle [Length = 4.0, Width = 5.0, Area = 20.00]
Triangle [Base = 6.0, Height = 4.0, Area = 12.00]
Circle [Radius = 2.0, Area = 12.57]
Rectangle [Length = 3.0, Width = 4.0, Area = 12.00]

Shapes After Sorting:
Triangle [Base = 6.0, Height = 4.0, Area = 12.00]
Rectangle [Length = 3.0, Width = 4.0, Area = 12.00]
Circle [Radius = 2.0, Area = 12.57]
Rectangle [Length = 4.0, Width = 5.0, Area = 20.00]
Circle [Radius = 3.0, Area = 28.27]

Equality Checking:
c1 equals c2: true
c1 equals c3: false
c1 equals r1: false
    */
