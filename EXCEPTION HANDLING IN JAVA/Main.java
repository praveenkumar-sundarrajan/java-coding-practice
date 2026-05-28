import java.util.*;

public class Main
{
	public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
	   try {
	  int age = sc.nextInt();   // expecting int
       System.out.println("Age: " + age);
      
	   
	   int[] arr = {3,3,2};
	   System.out.println(arr[4]);
	   
	   int a = 10/0;
	   
	   }
	   catch(NullPointerException e)
	   {
	       System.out.println(e);
	   }
	   catch(StringIndexOutOfBoundsException e)
	   {
	       System.out.println(e);
	   }
	   catch(InputMismatchException	e)
	   {
	       System.out.println(e);
	   }
	   catch(ArithmeticException e)
	   {
	       System.out.println(e);
	   }
	   
	   catch(Exception e)
	   {
	       System.out.println(e);
	   }
	   finally
	   {
	       System.out.println("this is always run");
	   }
	} 
}
