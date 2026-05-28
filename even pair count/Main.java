import java.util.*;
public class Main
{
	public static void main(String[] args)
	{
	
	Scanner sc = new Scanner(System.in);
	int a=sc.nextInt();
	int arr[] = new int[a];
	for(int i=0;i<arr.length;i++)
	{
	    arr[i]=sc.nextInt();
	}
// 	int c=0;
// 	for(int i=0;i<a;i++)
// 	{
// 	    for(int j=i+1;j<a;j++)
// 	    {
// 	        if((arr[i]+arr[j])%2==0)
// 	        {
// 	            c++;
// 	        }
// 	    }
// 	}
// 	System.out.print(c);
     int even=0,odd=0;
     for(int val:arr)
     {
         if(val%2==0) even++;
         else odd++;
         
     }
     int p = even*(even-1)/2 + odd*(odd-1)/2;
     System.out.print(p);
	}
}
