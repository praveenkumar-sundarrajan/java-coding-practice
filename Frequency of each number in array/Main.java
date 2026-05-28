// Find the frequency in the array element 
// input: arr={1,2,4,5,1,2};

import java.util.*;
public class Main{
public static void main (String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] ar = new int[n];
    for(int i=0;i<n;i++)
    {
        ar[i]=sc.nextInt();
    }
    
    Map<Integer,Integer> map = new HashMap<>();
    
    for(int i:ar)
    {
        map.put(i,map.getOrDefault(i,0)+1);
    }
    for(int c:map.keySet())
    {
        System.out.println(c+"->"+map.get(c));
    }
    
    
}
}