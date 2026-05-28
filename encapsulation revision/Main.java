// 1.simple application
import java.util.*;
class student
{
    private int id;
    void getdate(int id)
    {
        this.id=id;
    }
    int setdate()
    {
       return id;
    }
}
public class Main
{
	public static void main(String[] args) 
	{
	student s = new student();
	s.getdate(1);
	System.out.print(s.setdate());
	}
}

// 2.bank application//
import java.util.*;
class account
{
    private int balance=80000;
    private int pin=122;
    
    public void setbalance(int amount,int enterpin)
    {
        if(isverified(enterpin))
        {
            if(amount<=balance)
            {
                balance=balance-amount;
                System.out.println("success");
            }
            else
            System.out.println("failed");
        }
        else
        {
            System.out.println("pin wrong");
        }
    }
    public boolean isverified(int enterpin)
    {
        return this.pin == enterpin;
    }
    public int getbalance()
    {
        return balance;
    }
}

public class Main
{
	public static void main(String[] args) {
	account a = new account();
	a.setbalance(2000,122);
	System.out.print(a.getbalance());
	}
}
