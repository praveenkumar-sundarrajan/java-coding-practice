import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int t=sc.nextInt();
	while(t-->=0)
	{
	int n = sc.nextInt();
	int copy=n;
	int sum=0;
	while(n!=0)
	{
	    sum = sum+n%10;
	    n/=10;
	}
  if(n%sum==0)
  {
    System.out.println("good no");
  }
  else
  System.out.println("Bad no");
	}
	}
}