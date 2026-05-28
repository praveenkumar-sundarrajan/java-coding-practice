Sample Input & Output

Input:

hello apple programming banana

Output:

Word with highest repeated letters: programming

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();
        
        String[] words = input.split(" ");
        String maxWord = "";
        int maxRepeatCount = 0;

        for (String word : words) {
            int repeatCount = getMaxRepeatedLetters(word);
            if (repeatCount > maxRepeatCount) {
                maxRepeatCount = repeatCount;
                maxWord = word;
            }
        }

        System.out.println("Word with highest repeated letters: " + maxWord);
    }

    // Function to calculate the max repeated letters in a word
    public static int getMaxRepeatedLetters(String word) {
        int[] count = new int[256]; // ASCII count
        for (char c : word.toCharArray()) {
            count[c]++;
        }

        int max = 0;
        for (int i : count) {
            if (i > 1) {
                max = Math.max(max, i);
            }
        }
        return max; // returns the highest frequency of any letter in the word
    }
}




import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();

        String[] words = input.split(" ");
        String maxWord = "";
        int maxRepeat = 0;

        for (String word : words) {
            int repeatCount = getMaxRepeatUsingMap(word);
            if (repeatCount > maxRepeat) {
                maxRepeat = repeatCount;
                maxWord = word;
            }
        }

        System.out.println("Word with highest repeated letters: " + maxWord);
        System.out.println("Count of repeated letters: " + maxRepeat);
    }

    // Function to calculate max repeated letters in a word using HashMap
    public static int getMaxRepeatUsingMap(String word) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : word.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int max = 0;
        for (int count : map.values()) {
            if (count > 1) {        // only repeated letters
                max = Math.max(max, count);
            }
        }

        return max;
    }
}