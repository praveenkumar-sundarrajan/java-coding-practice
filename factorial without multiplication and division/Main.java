import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int val=n;
	for(int i=n-1;i>=1;i--)
	{
	    int s = 0;
	    for(int j = 1;j<=i;j++)
	    {
	        s=s+val;
	    }
	    val=s;
	}
    System.out.println(val);
	}
}
 import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int val=n;
	for(int i=n-1;i>=1;i--)
	{
	    int s = 0;
	    for(int j = 1;j<=i;j++)
	    {
	        s=val-s;
	    }
	    val=s;
	}
    System.out.println(val);
	}
}
