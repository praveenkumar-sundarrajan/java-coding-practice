import java.util.*;

public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String str= sc.next();
	int key = sc.nextInt();
	String result = "";
	for(int i=0;i<str.length();i++)
	{
	    char ch = str.charAt(i);
	    if(Character.isUpperCase(ch))
	    {
	        char c=(char)((ch-'A'+key)%26+'A');
	        result+=c;
	    }
	    else if(Character.isLowerCase(ch))
	    {
	        char c = (char)((ch-'a'+key)%26+'a');
	        result+=c;
	    }
	    else if(Character.isDigit(ch))
	    {
	        char c = (char)((ch-'0'+key)%26+'0');
	        result+=c;
	    }
	    else
	    {
	        result+=ch;
	        
	    }
	}
	System.out.print(result);
	
	
}