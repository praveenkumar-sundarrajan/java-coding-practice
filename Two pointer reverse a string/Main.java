import java.util.*;
public class Main
{
	public static void main(String[] args) 
	{
	Scanner sc = new Scanner(System.in);
	String s= sc.nextLine();
	StringBuilder n= new StringBuilder();
int c=0;
	for(int i=s.length()-1;i>=0;i--)
	{
	    n.append(s.charAt(i));
	}
	System.out.println(n.toString());
	}
}







