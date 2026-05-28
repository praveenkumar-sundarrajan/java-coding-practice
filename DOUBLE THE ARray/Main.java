
public class Main
{
	public static void main(String[] args) {
		
		int arr[]={12,3,4,3,3,2,2};
		int arr1[]=new int[2*arr.length];
		for(int i=0;i<arr.length;i++)
		{
		    arr1[i]=arr[i];
		}
		
		for(int i=arr.length;i<arr1.length;i++)
		{
		    arr1[i]=arr1[i-arr.length];
		}
		for(int i=0;i<arr1.length;i++)
		{
		System.out.println(arr1[i]);
		}
	}
}
