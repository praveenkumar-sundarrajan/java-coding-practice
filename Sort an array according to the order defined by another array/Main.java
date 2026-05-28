Input:
11
2 1 2 5 7 1 9 3 6 8 8
4
2 1 8 3
Output:
2 2 1 1 8 8 3 5 6 7 9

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
	
	Arrays.sort(arr);
	
	List<Integer> list = new ArrayList<>();
	List<Integer> used= new ArrayList<>();
	for(int i:arr2)
	{
	    for(int j:arr)
	    {
	        if(i==j)
	        {
	            list.add(j);
	            used.add(j);
	        }
	    }
	}
	for(int c:arr)
	{
	    if(!used.contains(c))
	    {
	        list.add(c);
	    }
	}
	for(int d:list)
	{
	    System.out.print(d+" ");
	}
    }
}

//OPTIMISED VERSION
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++) arr[i] = sc.nextInt();
        
        int k = sc.nextInt();
        int arr2[] = new int[k];
        for(int i = 0; i < k; i++) arr2[i] = sc.nextInt();
        
        Map<Integer, Integer> freq = new HashMap<>();
        for(int num : arr)
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        
        // First, elements in arr2 order
        for(int num : arr2) {
            if(freq.containsKey(num)) {
                int count = freq.get(num);
                for(int i = 0; i < count; i++)
                    System.out.print(num + " ");
                freq.remove(num);
            }
        }
        
        // Remaining elements sorted
        List<Integer> remaining = new ArrayList<>();
        for(int num : freq.keySet()) {
            int count = freq.get(num);
            for(int i = 0; i < count; i++)
                remaining.add(num);
        }
        Collections.sort(remaining);
        for(int num : remaining)
            System.out.print(num + " ");
    }
}