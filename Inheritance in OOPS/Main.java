// ////Grandpa class
class Grandpa {
    void grandpaInfo() {
        System.out.println("I am the grandpa.");
    }
}
// Father class inherits Grandpa
class Father extends Grandpa {
    void fatherInfo() {
        System.out.println("I am the father.");
    }
}
// Child class inherits Father
class Child extends Father {
    void childInfo() {
        System.out.println("I am the child.");
    }
}
// Main class
public class Main {
    public static void main(String[] args) {
        Child c = new Child();

        c.grandpaInfo(); // inherited from Grandpa
        c.fatherInfo();  // inherited from Father
        c.childInfo();   // own method
    }
}






// Parent class
class Employee {
    String name;
    int id;

    void work() {
        System.out.println(name + " is working.");
    }
}

// Child class
class Developer extends Employee {
    String programmingLanguage;

    void develop() {
        System.out.println(name + " is coding in " + programmingLanguage);
    }
}

// Child class
class Manager extends Employee {
    void manage() {
        System.out.println(name + " is managing the team.");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Developer dev = new Developer();
        dev.name = "Praveen";
        dev.id = 101;
        dev.programmingLanguage = "Java";
        dev.work();      // inherited from Employee
        dev.develop();   // own method

        Manager mgr = new Manager();
        mgr.name = "Kumar";
        mgr.id = 102;
        mgr.work();      // inherited from Employee
        mgr.manage();    // own method
    }
}
