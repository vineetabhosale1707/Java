class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void display() {
        System.out.println("Brand: " + brand);
    }
}

class Bike extends Vehicle {
    String model;

    Bike(String brand, String model) {
        super(brand);
        this.model = model;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Bike Model: " + model);
    }
}

class Car extends Vehicle {
    String model;

    Car(String brand, String model) {
        super(brand);
        this.model = model;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Car Model: " + model);
    }
}

public class Problem2 {
    public static void main(String[] args) {
        Bike b1 = new Bike("Honda", "Activa");
        Car c1 = new Car("Tata", "Nexon");

        System.out.println("Bike Details:");
        b1.display();

        System.out.println("\nCar Details:");
        c1.display();
    }
}