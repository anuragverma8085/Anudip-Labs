public class Main {
    public static void main(String[] args) {

        Car car = new Car("Honda", "City", 2020, 180);
        Bike bike = new Bike("Yamaha", "R15", 2021, 160);

        System.out.println("Car Details:");
        System.out.println(car.make + " " + car.model + " " + car.year + " " + car.maximumSpeed);
        car.drive();

        System.out.println();

        System.out.println("Bike Details:");
        System.out.println(bike.make + " " + bike.model + " " + bike.year + " " + bike.maximumSpeed);
        bike.drive();
    }
}
class Vehicle {
    String make;
    String model;
    int year;
    int maximumSpeed;
    Vehicle(String make, String model, int year, int maximumSpeed) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.maximumSpeed = maximumSpeed;
    }
    void drive() {
        System.out.println("Vehicle is driving...");
    }
}

class Car extends Vehicle {

    Car(String make, String model, int year, int maximumSpeed) {
        super(make, model, year, maximumSpeed);
    }

    @Override
    void drive() {
        System.out.println(make + " " + model + " Car is driving.");
    }
}

class Bike extends Vehicle {

    Bike(String make, String model, int year, int maximumSpeed) {
        super(make, model, year, maximumSpeed);
    }

    @Override
    void drive() {
        System.out.println(make + " " + model + " Bike is driving.");
    }
}
