import java.util.Scanner;

abstract class Shape {
    abstract void rectangleArea(double length, double width);
    abstract void squareArea(double side);
    abstract void circleArea(double radius);
}

class Area extends Shape {
    @Override
    void rectangleArea(double length, double width) {
        double area = length * width;
        System.out.printf("Area of Rectangle: %.2f%n", area);
    }

    @Override
    void squareArea(double side) {
        double area = side * side;
        System.out.printf("Area of Square: %.2f%n", area);
    }

    @Override
    void circleArea(double radius) {
        double area = Math.PI * radius * radius;
        System.out.printf("Area of Circle: %.2f%n", area);
    }
}

public class AreaCalculator {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);
        Shape shape = new Area();  // Runtime polymorphism

        System.out.print("Enter length and width of rectangle: ");
        double length = scanner.nextDouble();
        double width = scanner.nextDouble();
        shape.rectangleArea(length, width);

        System.out.print("Enter side of square: ");
        double side = scanner.nextDouble();
        shape.squareArea(side);

        System.out.print("Enter radius of circle: ");
        double radius = scanner.nextDouble();
        shape.circleArea(radius);

        scanner.close();
    }
}
