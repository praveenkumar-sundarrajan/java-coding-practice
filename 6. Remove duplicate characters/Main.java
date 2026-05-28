import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] arr = str.toCharArray();
        LinkedHashSet<Character> s = new LinkedHashSet<>();
        for(char i: arr){
        s.add(i);
        }
        // StringBuilder st = new StringBuilder();
        for(char i:s)
        {
        // String t = s.toString();
        System.out.print(i);
        
        }
        
        
        }
}
