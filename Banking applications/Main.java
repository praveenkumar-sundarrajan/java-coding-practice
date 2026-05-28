import java.util.ArrayList;
import java.util.Scanner;

// this is the Base class
class Account {
    private int accountNumber;
    private String holderName;
    protected double balance;

     public Account(int accountNumber, String holderName, double balance)
     {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
     }

    public int getAccountNumber()
    {
        return accountNumber;
    }

    public String getHolderName() 
    {
        return holderName;
    }

    public double getBalance()
    {
        return balance;
    }

    public void deposit(double amount) 
    {
        if (amount > 0)
        {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        } else
        {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount)
    {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void displayDetails() 
    {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Balance        : " + balance);
    }
}

/// this is the Child class
class SavingsAccount extends Account {

    public SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Account Type   : Savings Account");
    }
}

// ///this is the Service class
class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void createAccount(Account account) {
        accounts.add(account);
        System.out.println("Account created successfully.");
    }

    public Account findAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }

    public void depositToAccount(int accountNumber, double amount)
    {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    public void withdrawFromAccount(int accountNumber, double amount) 
    {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    public void showAccountDetails(int accountNumber) 
    {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.displayDetails();
        } else {
            System.out.println("Account not found.");
        }
    }

    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (Account acc : accounts) {
            System.out.println("<-------------END--------------->");
            acc.displayDetails();
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== BANKING APPLICATION =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account Details");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    SavingsAccount sa = new SavingsAccount(accNo, name, balance);
                    bank.createAccount(sa);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int depAcc = sc.nextInt();
                    System.out.print("Enter Deposit Amount: ");
                    double depAmt = sc.nextDouble();
                    bank.depositToAccount(depAcc, depAmt);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int withAcc = sc.nextInt();
                    System.out.print("Enter Withdraw Amount: ");
                    double withAmt = sc.nextDouble();
                    bank.withdrawFromAccount(withAcc, withAmt);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int viewAcc = sc.nextInt();
                    bank.showAccountDetails(viewAcc);
                    break;

                case 5:
                    bank.showAllAccounts();
                    break;

                case 6:
                    System.out.println("Thank you for using Banking Application.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}