🔹 Example 1

Input:

I love programming in Java

Output:

programming
🔹 Example 2

import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	String s  = sc.nextLine();
	String str[] = s.split(" ");
	int max=0;
	String st="";
	for(int i=0;i<str.length;i++)
	{
	    int a=str[i].length();
	    if(max<a)
	    {
	        max=a;
	        st=str[i];
	    }
	    
	}
	System.out.println(st);
	}
}
//OPTIMEL//

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        
        String maxWord = "";
        String currentWord = "";
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                currentWord += s.charAt(i);
            } else {
                if (currentWord.length() > maxWord.length()) {
                    maxWord = currentWord;
                }
                currentWord = "";
            }
        }
        
        // Check last word
        if (currentWord.length() > maxWord.length()) {
            maxWord = currentWord;
        }
        
        System.out.println(maxWord);
    }
}