Input:

String 1: computer
String 2: cat

Output:

ompuer

Input:

String 1: hello world
String 2: low

Output:

he rd

import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String a=sc.nextLine();
		String b = sc.nextLine();
		StringBuilder str = new StringBuilder();
		Set<Character> s = new HashSet<>();
		for(int i=0;i<b.length();i++)
		{
		    s.add(b.charAt(i));
		}
		for(int i=0;i<a.length();i++)
		{
		    if(!s.contains(a.charAt(i)))
		    {
		        str.append(a.charAt(i));
		    }
		}
		System.out.println(str.toString());
		
		
		
	}
}
