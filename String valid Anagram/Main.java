import java.util.*;
public class Main
{
	public static void main(String[] args) 
	{
	Scanner sc = new Scanner(System.in);
	
	String s1 = sc.nextLine();
	
	String s2 = sc.nextLine();
	
	char[] arr = s1.toCharArray();
	char[] arr1 = s2.toCharArray();
	
	if(s1.length()!=s2.length())
	{
	    System.out.println("false");
	    
	}
	
	else
	{
	    Arrays.sort(arr);
	    Arrays.sort(arr1);
	    
	    if(Arrays.equals(arr,arr1))
	    {
	       
	    System.out.println("true");
	   
	    }
	    else
	    {
	        System.out.println("false");
	    }
	}
	
	    
	}
}


