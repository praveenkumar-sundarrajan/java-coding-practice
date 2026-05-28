import java.util.*;
public class Main

{
    public static int sumofsquares(int n)
    {
        int sum=0,s;
        while(n>0)
        {
            int d=n%10;
            s=d*d;
            sum=sum+s;
            n=n/10;
        }
        return sum;
    }
    
        

    public static boolean isHappy(int n)
    {
        HashSet<Integer> seen  = new HashSet<>();
        while(n !=1 && !seen.contains(n))
        {
            seen.add(n);
            n=sumofsquares(n);
        }
        return n==1;
    }
    
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	if(isHappy(n))
	{
	    System.out.print("happy number");
	}
	else
	{
	    System.out.println("not a happy number");
	}
		
	}
}

//  This code is contributed by Vansh Sodhi.
//  Java program to check if a number is a Happy number or
//  not.

class GFG {

    // method - returns true if the input is a happy
    //  number else returns false
    static boolean isHappynumber(int n)
    {
        int sum = n, x = n;

        // this loop executes till the sum of square of
        // digits obtained is not a single digit number
        while (sum > 9) {
            sum = 0;

            // this loop finds the sum of square of digits
            while (x > 0) {
                int d = x % 10;
                sum += d * d;
                x /= 10;
            }
            x = sum;
        }
        if (sum == 1 || sum == 7)
            return true;
        return false;
    }

    // Driver code
    public static void main(String[] args)
    {
        int n = 13;
        if (isHappynumber(n))
            System.out.println(n + " is a Happy number");
        else
            System.out.println(n
                               + " is not a Happy number");
    }
}
