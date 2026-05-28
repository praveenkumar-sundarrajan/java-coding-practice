import java.util.Scanner;

class Account
{
    private int balance;
    private int pin;

    Account(int balance, int pin)
    {
        this.balance = balance;
        this.pin = pin;
    }

    void withdraw(int amount, int pin)
    {
        if(verify(pin))
        {
            if(amount <= balance)
            {
                balance = balance - amount;
                System.out.println("Withdrawal successful");
            }
            else
            {
                System.out.println("Insufficient balance");
            }
        }
        else
        {
            System.out.println("Wrong PIN");
        }
    }

    public boolean verify(int pin)
    {
        return this.pin == pin;
    }

    public int getBalance()
    {
        return balance;
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Initial Balance:");
        int balance = sc.nextInt();

        System.out.println("Set your PIN:");
        int pin = sc.nextInt();

        Account acc = new Account(balance, pin);

        System.out.println("Enter withdrawal amount:");
        int amount = sc.nextInt();

        System.out.println("Enter PIN to verify:");
        int userPin = sc.nextInt();

        acc.withdraw(amount, userPin);

        System.out.println("Current Balance: " + acc.getBalance());
    }
}