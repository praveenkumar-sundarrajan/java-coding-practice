import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	int n=sc.nextInt();
	int arr[] = new int[n];
	for(int i=0;i<arr.length;i++)
	{
	    arr[i]=sc.nextInt();
	}
	int num[] = new int[n];
	int k=0;
	int j=arr.length-1;
	Arrays.sort(arr);
	for(int i=0;i<arr.length;i++)
	{
	    if(i%2==0)
	    {
	     num[k]=arr[i];
	     k++;
	    }
	    else
	    {
	        num[j]=arr[i];
	        j--;
	    }
	}
	for(int i=0;i<num.length;i++)
	{
	    System.out.print(num[i]+ " ");
	}
	}
}
