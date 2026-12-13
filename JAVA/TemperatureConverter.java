import java.util.Scanner;

abstract class Temperature {
    double temp;

    public void setTempData(double temp) {
        this.temp = temp;
    }

    abstract void changeTemp();
}

class Fahrenheit extends Temperature {
    double ctemp;

    @Override
    void changeTemp() {
        ctemp = (5.0 / 9.0) * (temp - 32);
        System.out.printf("Temperature in Celsius: %.2f°C%n", ctemp);
    }
}

class Celsius extends Temperature {
    double ftemp;

    @Override
    void changeTemp() {
        ftemp = (9.0 / 5.0) * temp + 32;
        System.out.printf("Temperature in Fahrenheit: %.2f°F%n", ftemp);
    }
}

public class TemperatureConverter {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);

        // Fahrenheit to Celsius
        System.out.print("Enter temperature in Fahrenheit: ");
        double fTemp = scanner.nextDouble();
        Fahrenheit f = new Fahrenheit();
        f.setTempData(fTemp);
        f.changeTemp();

        // Celsius to Fahrenheit
        System.out.print("Enter temperature in Celsius: ");
        double cTemp = scanner.nextDouble();
        Celsius c = new Celsius();
        c.setTempData(cTemp);
        c.changeTemp();

        scanner.close();
    }
}
