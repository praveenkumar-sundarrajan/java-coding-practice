import java.util.*;
class S {
    private String name;
    private int age;// instance variable → global for this object

    void setName(String n,int a) {
        name = n;
        age=a;// accessible here
    }

    void getName() {
        System.out.println(name);
        System.out.println(age); // accessible here
    }
}

public class Main {
    public static void main(String[] args) {
       S s = new S();
        s.setName("John",38);
        s.getName(); // John
    }
}




// Class demonstrating encapsulation
class BankAccount {
    private double balance; // private variable → cannot access directly

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited successfully.");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Method to withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn successfully.");
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
        }
    }

    // Method to view balance
    public void showBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(); // create object

        // Call functions directly
        account.deposit(500);     // deposit 500
        account.showBalance();    // show balance

        account.withdraw(200);    // withdraw 200
        account.showBalance();    // show balance

        account.withdraw(400);    // try to withdraw more than balance
        account.showBalance();    // show balance
    }
}


class User {
    private String password;

    public void setPassword(String p) {
        if(p.length() >= 6) password = p;
    }

    public boolean checkPassword(String p) {
        return password.equals(p);
    }
}

