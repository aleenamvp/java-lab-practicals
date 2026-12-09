class Area {

    int calc(int side) {
        return side * side;
    }

    int calc(int length, int breadth) {
        return length * breadth;
    }

    double calc(double radius) {
        return 3.14 * radius * radius;
    }
}

public class Practical3 {
    public static void main(String[] args) {

        Area a = new Area();

        System.out.println("Square: " + a.calc(5));
        System.out.println("Rectangle: " + a.calc(4, 6));
        System.out.println("Circle: " + a.calc(2.0));
    }
}
