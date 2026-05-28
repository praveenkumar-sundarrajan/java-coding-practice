//optimul

Input:

dcba

Output:

abcd
🔹 Example 2

Input:

programming

Output:

aggimmnoprr

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        
        char[] arr = s.toCharArray();   // Convert string to char array
        Arrays.sort(arr);               // Sort characters
        
        String sorted = new String(arr); // Convert back to string
        System.out.println(sorted);
    }
}

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        
        char[] arr = s.toCharArray();
        
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        
        System.out.println(new String(arr));
    }
}