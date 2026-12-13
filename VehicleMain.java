class Vehicle {
    int numberOfTyres;
    public void commute() {
        System.out.println("Vehicle is commuting using " + numberOfTyres + " tyres");
    }
}

class TwoWheeler extends Vehicle {
    TwoWheeler() {
        numberOfTyres = 2;
    }
    public void commute() {
        System.out.println("TwoWheeler is commuting using " + numberOfTyres + " tyres");
    }
    public void balance() {
        System.out.println("TwoWheeler is balancing");
    }
}

class Motorcycle extends TwoWheeler {
    public double petrolCapacity;
    public void start() {
        System.out.println("Motorcycle is starting");
    }
}

public class VehicleMain {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.commute();
        TwoWheeler two = new TwoWheeler();
        two.commute();
        two.balance();
        Motorcycle motor = new Motorcycle();
        motor.commute();
        motor.balance();
        motor.start();
    }
}
