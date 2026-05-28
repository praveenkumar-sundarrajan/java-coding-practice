import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String s = sc.nextLine();
	
	
	
	Stack<Character> st = new Stack<>();
	
	
	for(int i=0;i<s.length();i++)
	{
	    st.push(s.charAt(i));
	}
	
	String rev ="";
	
	while(!st.isEmpty())
	{
	    Character e = st.pop();
	    rev+=e;
	}
	
	System.out.println(rev.toString());
	
	
	}
}
