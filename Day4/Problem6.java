class AreaCalculator {

    double area(double side) {
        return side * side;
    }

    double area(double length, double breadth) {
        return length * breadth;
    }

    double area(int radius) {
        return 3.14 * radius * radius;
    }
}

public class Problem6 {
    public static void main(String[] args) {
        AreaCalculator a = new AreaCalculator();

        System.out.println("Area of Square: " + a.area(5.0));
        System.out.println("Area of Rectangle: " + a.area(10.0, 5.0));
        System.out.println("Area of Circle: " + a.area(7));
    }
}