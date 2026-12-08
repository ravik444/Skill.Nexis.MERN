class Vehicle {
    public void start() { System.out.println("Vehicle is starting."); }
    public void displayType() { System.out.println("This is a vehicle."); }
}

class Car extends Vehicle {
    @Override
    public void start() { System.out.println("Car starts with a key or push button."); }
    @Override
    public void displayType() { System.out.println("This is a car."); }
}

class Bike extends Vehicle {
    @Override
    public void start() { System.out.println("Bike starts using self-start or kick."); }
    @Override
    public void displayType() { System.out.println("This is a bike."); }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Vehicle vehicle = new Car();
        vehicle.displayType();
        vehicle.start();

        vehicle = new Bike();
        vehicle.displayType();
        vehicle.start();
    }
}
