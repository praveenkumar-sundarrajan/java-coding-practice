Input:
arr1 = [1, 2, 3, 4, 5]
arr2 = [2, 4, 5]
Output:
Yes, arr2 is a subset of arr1
Input:
arr1 = [1, 2, 3, 4, 5]
arr2 = [2, 6]
Output:
No, arr2 is not a subset of arr1

import java.util.*;
public class Main
{
	public static void main(String[] args) 
	{
	Scanner sc = new Scanner(System.in);
	
	int n=sc.nextInt();
	int arr[] = new int[n];
	for(int i=0;i<arr.length;i++)
	{
	    arr[i]=sc.nextInt();
	}
	int k=sc.nextInt();
	int arr2[] = new int[k];
	
	for(int i=0;i<arr2.length;i++)
	{
	    arr2[i]=sc.nextInt();
	}
	boolean issubset =true;
	for(int i:arr2)
	{
	    boolean found=false;
	    for(int j:arr)
	    {
	        if(i==j)
	        {
	         found=true;
	         break;
	        }
	        
	    }
	    if(!found)
     	{
	    issubset=false;
	    break;
     	}
	}
	
	if(issubset)
	{
	    System.out.println("Yes");
	}
	else{
	    System.out.println("No");
	}
	
}
}
///OPTIMISED
import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {2, 4, 5};

        Set<Integer> set = new HashSet<>();
        for(int num : arr1) {
            set.add(num);
        }

        boolean isSubset = true;
        for(int num : arr2) {
            if(!set.contains(num)) {
                isSubset = false;
                break;
            }
        }

        if(isSubset)
            System.out.println("Yes, arr2 is a subset of arr1");
        else
            System.out.println("No, arr2 is not a subset of arr1");
    }
}