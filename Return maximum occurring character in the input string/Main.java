Input:

programming

Output:

Maximum occurring character: r
Frequency: 2
//this is code
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String s =sc.nextLine();
	Map<Character,Integer> map = new HashMap<>();
	for(char c:s.toCharArray())
	{
	    map.put(c,map.getOrDefault(c,0)+1);
	} 
	
	char maxchar=s.charAt(0);
	int max=map.get(maxchar);
	for(int i=1;i<s.length();i++)
	{
	    if(map.get(s.charAt(i))>max)
	    {
	        max=map.get(s.charAt(i));
	        maxchar=s.charAt(i);
	    }
	}
	
	System.out.println(max);
	System.out.println(maxchar);
	
}
}
Input:
programming
Output:
Maximum occurring characters: r g m 
Frequency: 2
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        Map<Character, Integer> map = new HashMap<>();

        // Count frequency
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Step 1: Find maximum frequency
        int max = 0;
        for (int value : map.values()) {
            if (value > max) {
                max = value;
            }
        }

        // Step 2: Print all characters with max frequency
        System.out.print("Maximum occurring characters: ");
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == max) {
                System.out.print(entry.getKey() + " ");
            }
        }

        System.out.println("\nFrequency: " + max);
    }
}