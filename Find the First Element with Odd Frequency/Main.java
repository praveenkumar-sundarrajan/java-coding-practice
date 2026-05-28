import java.util.*;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char[] arr = new char[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = Character.toLowerCase(sc.next().charAt(0));
        }

        // Use LinkedHashMap to maintain order
        Map<Character, Integer> map = new LinkedHashMap<>();

        for(char ch : arr)
        {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        boolean found = false;

        // Check in insertion order
        for(char ch : arr)
        {
            if(map.get(ch) % 2 != 0)
            {
                System.out.println(ch);
                found = true;
                break;
            }
        }

        if(!found)
        {
            System.out.println("All colors are even");
        }
    }
}
Sample test cases :
Input 1 :
7
r g b b g y y
Output 1 :
r
Input 2 :
10
a b b b c c c a f c
Output 2 :
b
Input 3 :
5
A B A C D
Output 3 :
b
Input 4 :
4
a b A B
Output 4 :
All colors are even

SP 💪 This is a frequency + case-insensitive + first occurrence problem.

We must:

1️⃣ Count frequency (case-insensitive)
2️⃣ Find character with odd frequency
3️⃣ If multiple → print the first occurring one in array
4️⃣ If none → print "All colors are even"

✅ Correct Java Solution
import java.util.*;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char[] arr = new char[n];

        for(int i = 0; i < n; i++)
        {
            arr[i] = Character.toLowerCase(sc.next().charAt(0));
        }

        // Use LinkedHashMap to maintain order
        Map<Character, Integer> map = new LinkedHashMap<>();

        for(char ch : arr)
        {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        boolean found = false;

        // Check in insertion order
        for(char ch : arr)
        {
            if(map.get(ch) % 2 != 0)
            {
                System.out.println(ch);
                found = true;
                break;
            }
        }

        if(!found)
        {
            System.out.println("All colors are even");
        }
    }
}
🔥 Why This Works
✔ Case-insensitive

We convert everything to lowercase:

Character.toLowerCase()
✔ Maintains Order

We use:

LinkedHashMap

So insertion order is preserved.

✔ First Odd

We loop again through original array and break at first odd.

✅ Example 3

Input:

5
A B A C D

After converting:

a b a c d

Frequency:
a → 2
b → 1
c → 1
d → 1

First odd = b

Output:

b
✅ Example 4

Input:

4
a b A B

After converting:

a b a b

Frequency:
a → 2
b → 2

Output:

All colors are even
