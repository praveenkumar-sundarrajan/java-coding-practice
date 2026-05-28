abstract class Vehicle {
    Vehicle() {
        System.out.println("Vehicle constructor called");
    }
    
    abstract void start(); // abstract method
}

class Car extends Vehicle {
    Car() {
        System.out.println("Car constructor called");
    }

    @Override
    void start() {
        System.out.println("Car started");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle c = new Car();
        c.start();
    }
}



// example 2
// abstract class Vehicle {
//     String brand;

//     Vehicle(String brand) {
//         this.brand = brand;
//     }

//     abstract void start(); // must be implemented by subclass

//     void fuel() {
//         System.out.println(brand + " is fueling");
//     }
// }

// class Car extends Vehicle {
//     Car(String brand) {
//         super(brand);
//     }

//     @Override
//     void start() {
//         System.out.println(brand + " car started");
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         Vehicle v = new Car("BMW");
//         v.start();  
//         v.fuel();   
//     }
// }
