import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String s = sc.nextLine();
	StringBuffer str = new StringBuffer(s);
	str.reverse();
	String d=str.toString();
	if(s.equals(d))
	{
	    System.out.println("Palindrome");
	    
	}
	else{
	    System.out.println("Not Palindrome");
	}
	
	}
}
