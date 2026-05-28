import java.util.*;
class Main {
    


    static void add(int a,int b) {
        System.out.println("Addition = " + (a + b));
    }

    static void sub(int a,int b) {
        System.out.println("Subtraction = " + (a - b));
    }

    public static void main(String[] args) {
        // passing values to constructor
        Main.add(10,4);
        Main.sub(1,3);
    }
}
