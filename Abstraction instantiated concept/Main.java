// //can we instantiate the abstract class

// An abstract class may contain abstract methods (methods without a body).

// abstract class Shape {
//     abstract void draw();
// }


// If Java allowed this:

// Shape s = new Shape(); 


// What is allowed then? ✅

// You can create an object of a concrete subclass and refer to it using an abstract class reference.

// abstract class Shape {
//     abstract void draw();
// }

// class Circle extends Shape {
//     void draw() {
//         System.out.println("Drawing Circle");
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         Shape s = new Circle(); // ✅ Allowed
//         s.draw();
//     }
// }
public abstract class ABStrC {
    public void printSomething() {
        System.out.println("Hello in abstract class");
    }
}
class Main {
    public static void main(String[] args) {

        ABStrC obj = new ABStrC() { }; // anonymous class
        obj.printSomething();
    }
  }//An abstract class cannot be instantiated directly, but it can be instantiated using an anonymous class which creates an unnamed subclass at runtime.
