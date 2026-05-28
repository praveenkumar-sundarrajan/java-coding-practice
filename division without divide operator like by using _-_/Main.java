import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int q = sc.nextInt();
	int c=0;
	while(n>=q)
	{
	    n=n-q;
	    c++;
	}
    System.out.println("quotient     " +c+"  rem   "+n);
	}
}