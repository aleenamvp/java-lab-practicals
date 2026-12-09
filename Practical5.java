abstract class Shape {
    abstract double area();
}

interface Printable {
    void print();
}

interface Scalable extends Printable {
    void scale(double f);
}

// Extends one class and implements interfaces
class Circle extends Shape implements Scalable {
    double r;

    Circle(double r) {
        this.r = r;
    }

    double area() {
        return 3.14 * r * r;
    }

    public void print() {
        System.out.println("Circle radius: " + r);
    }

    public void scale(double f) {
        r = r * f;
    }
}

public class Practical5 {
    public static void main(String[] args) {
        Circle c = new Circle(10);

        c.print();
        System.out.println("Area: " + c.area());

        c.scale(2);

        c.print();
        System.out.println("New area: " + c.area());
    }
}
