//DIAMOND PROBLEM CODE
The Diamond Problem happens in multiple inheritance when:

One base class is inherited by two child classes

A fourth class inherits from both child classes

Now the fourth class gets two copies of base class → creates confusion (ambiguity)

🧠 Why Called Diamond?

Because inheritance structure looks like a diamond shape:

        A
       / \
      B   C
       \ /
        D

A → Base class

B, C → Derived from A

D → Derived from B and C

❌ What Is The Problem?

If class A has a method like:

show()

Then class D inherits it:

Once via B

Once via C

👉 So compiler gets confused:
Which show() should D use?
This is called ambiguity problem.


interface A {
    default void display() {
        System.out.println("Display from Interface A");
    }
}

// B overrides A
interface B extends A {
    default void display() {
        System.out.println("Display from Interface B");
    }
}

// C overrides A
interface C extends A {
    default void display() {
        System.out.println("Display from Interface C");
    }
}

// ❌ Diamond Problem happens here
class D implements B, C {
    // No override method here
}

// Main class
public class Main {
    public static void main(String[] args) {

        D obj = new D();
        obj.display();   // ❌ Compile-time error

    }
}
///SOLUTION///
interface A {
    default void display() {
        System.out.println("Display from Interface A");
    }
}

// Interface B overrides A method
interface B extends A {
    default void display() {
        System.out.println("Display from Interface B");
    }
}

// Interface C overrides A method
interface C extends A {
    default void display() {
        System.out.println("Display from Interface C");
    }
}

// Diamond Problem occurs here
class D implements B, C {

    // Must override to remove ambiguity
    @Override
    public void display() {

        // You can choose which one to call
        B.super.display();
        C.super.display();

        System.out.println("Diamond Problem Resolved in Class D");
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        D obj = new D();
        obj.display();

    }
}