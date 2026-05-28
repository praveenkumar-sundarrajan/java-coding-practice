import java.util.*;
public class Main
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s = sc.nextLine();
        int k = sc.nextInt();
        
        int n = s.length();
        int modulo = k % n;  // handle k > n
        
        char[] arr = s.toCharArray();
        ArrayList<Character> str = new ArrayList<>();
        
        // Corrected: start from modulo, not modulo+1
        for(int i = modulo; i < arr.length; i++) {
            str.add(arr[i]);
        }
        for(int i = 0; i < modulo; i++) {
            str.add(arr[i]);
        }
        
        // Convert ArrayList<Character> to String
        StringBuilder sb = new StringBuilder();
        for(char c : str) sb.append(c);
        
        System.out.println(sb.toString());
    }
}


solution 2:

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int k = sc.nextInt();

        int n = s.length();
        k = k % n; // handle k > n

        if (k == 0) {
            System.out.println(s);
            return;
        }

        String rotated = s.substring(k) + s.substring(0, k);
        System.out.println(rotated);
    }
}


solution 3

import java.util.*;

public class Main {

    public static void reverse(char[] arr, int i, int j) {
        while (i < j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int k = sc.nextInt();
        
        int n = s.length();
        k %= n;    // handle k > n

        char[] arr = s.toCharArray();

        // RIGHT ROTATION using reversal
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);

        System.out.println(new String(arr));
    }
}

