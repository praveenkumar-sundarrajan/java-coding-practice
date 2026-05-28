//n= 5
// arr=7 4 8 2 9 
// output =3
import java.util.*;
public class Main
{
	public static void main(String[] args) 
	{
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int arr[] = new int[n];
    for(int i=0;i<n;i++)
    {
        arr[i] = sc.nextInt();
    }
    int c=0,max=0;
    for(int val:arr)
    {
        if(val>max)
        {
            max=val;
            c++;
        }
    }
    System.out.print(c);
    
	}
}