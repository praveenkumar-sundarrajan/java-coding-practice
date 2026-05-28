import java.util.*;
public class Main
{
	public static void main(String[] args)
	{
	
	Scanner sc = new Scanner(System.in);
	String str=sc.next();
	String str1= sc.next();
	
	Map<Character, Integer> map = new HashMap<>();
	
	for(int i=0;i<str.length();i++)
	{
	    char ch = str.charAt(i);
	    map.put(ch,map.getOrDefault(ch,0)+1);
	    
	}
	int sum = 0;
	for(int i=0;i<str1.length();i++)
	{
	     char ch1 = str1.charAt(i);
	     if(map.containsKey(ch1))
	     {
	         sum=sum+map.get(ch1);
	         map.remove(ch1);
	     }
	}
	System.out.print(sum);
	

	}
}