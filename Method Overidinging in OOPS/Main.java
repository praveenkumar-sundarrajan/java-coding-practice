import java.util.*;
class cat
{
    int a,b;
    public int add(int a,int b)
    {
        return a+b;
    }
} 
    class dog extends cat
    {
        public float add(int a,int b,int c)
        {
        return a*b*c;
    
        }
    }
    
public class Main
{
	public static void main(String[] args) 
	{
	    Scanner sc = new Scanner(System.in);
	    cat obj = new cat();
	    System.out.println(obj.add(5,4));
	    System.out.println(obj.add(7,3,3));
	}
}
