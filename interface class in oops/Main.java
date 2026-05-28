interface Vehicle {
    void start();    // method signature only
    void stop();     
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car started");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped");
    }
}

class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike started");
    }

    @Override
    public void stop() {
        System.out.println("Bike stopped");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start(); // Car started
        v2.start(); // Bike started
    }
}
ex-2


interface Vehicle {
    int WHEELS = 4; // constant

    void start(); // abstract method

    default void fuel() {
        System.out.println("Fueling vehicle...");
    }
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car started with " + WHEELS + " wheels");
    }
}

public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.start(); // Car started with 4 wheels
        c.fuel();  // Fueling vehicle...
    }
}
