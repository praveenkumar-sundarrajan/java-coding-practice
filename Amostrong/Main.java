import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a= sc.nextInt();
		int sum,amstrong=0;
		int i=0;
		int vary = a;
		while(a>0)
		{
		   i=a%10;
		   sum=i*i*i;
		   amstrong=amstrong+sum;
		   a=a/10;
		   
		}
		if(amstrong==vary)
		{
		System.out.print("amstrong");
		}
		else{
		    System.out.println("not a amstrong");
		}
	}
}
