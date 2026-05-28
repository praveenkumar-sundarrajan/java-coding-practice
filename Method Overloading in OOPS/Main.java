import java.util.*;
public class Main
{
    public int add(int a,int b)
    {
        return a+b;
    }
    
    public int add(int a , int b,int c)
    {
        return a*b^c;
        
    }
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    Main obj = new Main();
	    System.out.println(obj.add(5,4));
	    System.out.println(obj.add(7,3,7));
	}
}
