class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

class Car extends Vehicle {

    Car(String brand, int speed) {
        super(brand, speed);
    }

    void carMethod() {
        System.out.println("This is a Car");
    }
}

class Bike extends Vehicle {

    Bike(String brand, int speed) {
        super(brand, speed);
    }

    void bikeMethod() {
        System.out.println("This is a Bike");
    }
}

public class VehicleDemo {
    public static void main(String[] args) {

        Car c = new Car("Honda", 120);
        c.display();
        c.carMethod();

        Bike b = new Bike("Yamaha", 100);
        b.display();
        b.bikeMethod();
    }
}