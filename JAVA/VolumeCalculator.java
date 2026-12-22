import java.util.Scanner;

// Interface with abstract method to display volume
interface Volume {
    void displayVolume();
}

// Cone class
class Cone implements Volume {
    private double radius;
    private double height;

    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public void displayVolume() {
        double volume = (1.0 / 3.0) * Math.PI * radius * radius * height;
        System.out.printf("Volume of Cone: %.2f%n", volume);
    }
}

// Hemisphere class
class Hemisphere implements Volume {
    private double radius;

    public Hemisphere(double radius) {
        this.radius = radius;
    }

    public void displayVolume() {
        double volume = (2.0 / 3.0) * Math.PI * radius * radius * radius;
        System.out.printf("Volume of Hemisphere: %.2f%n", volume);
    }
}

// Cylinder class
class Cylinder implements Volume {
    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public void displayVolume() {
        double volume = Math.PI * radius * radius * height;
        System.out.printf("Volume of Cylinder: %.2f%n", volume);
    }
}

public class VolumeCalculator {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter radius and height of Cone: ");
        double coneRadius = scanner.nextDouble();
        double coneHeight = scanner.nextDouble();

        System.out.print("Enter radius of Hemisphere: ");
        double hemisphereRadius = scanner.nextDouble();

        System.out.print("Enter radius and height of Cylinder: ");
        double cylinderRadius = scanner.nextDouble();
        double cylinderHeight = scanner.nextDouble();

        Volume cone = new Cone(coneRadius, coneHeight);
        Volume hemisphere = new Hemisphere(hemisphereRadius);
        Volume cylinder = new Cylinder(cylinderRadius, cylinderHeight);

        cone.displayVolume();
        hemisphere.displayVolume();
        cylinder.displayVolume();
    }
}
  