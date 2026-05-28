import java.util.Scanner; ////// Abstraction
abstract class Vehicle {

    // Encapsulation
    private String brand;
    private int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() 
    {
        return speed;
    }// Abstract method
    public abstract void start();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}
class Car extends Vehicle {

    public Car(String brand, int speed) {
        super(brand, speed);
    }

    // Polymorphism (Method Overriding)
    public void start() {
        System.out.println("Car starts with key ignition.");
    }
}
class Bike extends Vehicle {

    public Bike(String brand, int speed) {
        super(brand, speed);
    }

    // Polymorphism
    public void start() {
        System.out.println("Bike starts with self-start button.");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Vehicle Type");
        System.out.println("1. Car");
        System.out.println("2. Bike");

        int choice = sc.nextInt();

        Vehicle v;

        if (choice == 1) {
            v = new Car("Toyota", 180);
        } else {
            v = new Bike("Yamaha", 120);
        }
        v.displayInfo();
        v.start();
    }
}