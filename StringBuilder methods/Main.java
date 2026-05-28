import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		String rev = "";
		
		StringBuilder str = new StringBuilder(s);
		str.reverse();
		System.out.println(str.toString());
		
		str.insert(5,"Java");
		System.out.println(str.toString());
		
		str.replace(1,2,"Python");
	System.out.println(str.toString());
	
	
	String re = str.substring(5, 10);
    System.out.println("Substring : " + re);
    
      char c = str.charAt(5);
        System.out.println("Character at index 5: " + c);
        
        str.deleteCharAt(5);
        System.out.println("After deleteCharAt: " + str);
        
           str.setCharAt(5, 'z');
        System.out.println("After setCharAt: " + str);
        
        
        System.out.println("Capacity: " + str.capacity());
        System.out.println("Length: " + str.length());
	}
}
