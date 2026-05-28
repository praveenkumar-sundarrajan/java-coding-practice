
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String s = sc.nextLine();
	int freq[] = new int[26];
	for(int i=0;i<s.length();i++)
	{
	    freq[s.charAt(i)-'a']++;
	}
	for(int i=0;i<s.length();i++)
	{
	    if(freq[s.charAt(i)-'a']==1)
	    {
	        System.out.println(s.charAt(i));
	    }
	}
	}
}
//map
import java.util.*;

public class NonRepeatingChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Step 1: Count frequency of each character
        Map<Character, Integer> freqMap = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Step 2: Print non-repeating characters
        System.out.print("Non-repeating characters: ");
        for (char c : str.toCharArray()) {
            if (freqMap.get(c) == 1) {
                System.out.print(c + " ");
            }
        }
    }
}