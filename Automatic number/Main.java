import java.util.*;

public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	int n=sc.nextInt();
	int s = n*n;
	
	if(s%(int)Math.pow(10,String.valueOf(n).length())==n)
	{
	    System.out.print("automatic number");
	    
	}
	else{
	    System.out.print("not a automatic number");
	    
	}

	}
}
