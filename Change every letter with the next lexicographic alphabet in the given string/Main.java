Input:

abcd

Output:

bcde

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        
        StringBuilder str = new StringBuilder();
        
        for(int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            
           
             {
                str.append((char)(ch + 1));
            }
        }
        
        System.out.println(str.toString());
    }
}