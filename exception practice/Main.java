import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    
	Scanner sc = new Scanner(System.in);
    int a=sc.nextInt();
    System.out.println("this is excepetion handling");
    try
    {
    int c=a/0;
    System.out.println("this is correct");
    }
   
    catch(ArithmeticException e){
        System.out.println("ArithmeticException" + e);
    }
    catch(InputMismatchException e)
    {
        System.out.println("thi is InputMismatchException");
    }
    
	}
}