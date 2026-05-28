2️⃣ Why Both Exist?

Even though both can have abstract methods, they serve different purposes:

A. Abstract Class

Use when:

You have some shared code (concrete methods) for multiple related classes.

You want instance variables in the base class.

You want to partially implement behavior.

Example:

abstract class Vehicle {
    String type; // shared variable

    Vehicle(String type) {
        this.type = type; // constructor
    }

    abstract void start();

    void info() { // concrete method
        System.out.println("Vehicle type: " + type);
    }
}

class Car extends Vehicle {
    Car() {
        super("Car");
    }

    void start() {
        System.out.println("Car started");
    }
}

public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.start(); // Car-specific behavior
        c.info();  // shared behavior from Vehicle
    }
}


✅ Use case: shared state + partial behavior + code reuse

B. Interface

Use when:

You want multiple inheritance (class can implement many interfaces).

You want to define a contract (methods the class must implement)

You don’t care about shared state; just behavior.

Example:

interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

class Duck implements Flyable, Swimmable {
    public void fly() {
        System.out.println("Duck is flying");
    }

    public void swim() {
        System.out.println("Duck is swimming");
    }
}

public class Main {
    public static void main(String[] args) {
        Duck d = new Duck();
        d.fly();
        d.swim();
    }
}


✅ Use case: multiple unrelated behaviors, no shared state

3️⃣ Simple Analogy

Abstract Class → “Template + some ready-made tools”

Example: Vehicle abstract class has type, info(), constructor → reusable.

Interface → “Contract / Checklist of actions”

Example: Flyable interface only says: “You must fly!”