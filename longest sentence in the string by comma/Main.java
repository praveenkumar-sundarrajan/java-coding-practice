// import java.util.*;
// public class Main
// {
// 	public static void main(String[] args) {
// 	   Scanner sc = new Scanner(System.in);
// 	   String str = sc.next();
	   
// 	   String arr[] = str.split(",");
// 	     for(int i = 0; i < arr.length; i++)
// 	      {
//           arr[i] = arr[i].replaceAll("\\s", "");
//          }
 
// 	   int max=arr[0].length();
// 	   for(int i=1;i<arr.length;i++)
// 	   {
// 	       if(max<arr[i].length())
// 	       {
// 	       max=arr[i].length();
// 	       }
	      
// 	   }
// 	    System.out.print(max);
// 	}
// }


import java.util.*;
public class Main
{
	public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
	   String str = sc.nextLine();
	   
	   String arr[] = str.split(",");
	   //  for(int i = 0; i < arr.length; i++)
	   //   {
    //       arr[i] = arr[i].replaceAll("\\s", "");
    //      }
 
	   int max=arr[0].length();
	   for(int i=1;i<arr.length;i++)
	   {
	       if(max<arr[i].length())
	       {
	       max=arr[i].length();
	       }
	      
	   }
	    System.out.print(max);
	}
}
