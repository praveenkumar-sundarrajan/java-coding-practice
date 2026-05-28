import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char[] arr = s.toCharArray();
        
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c:arr)
        {
          map.put(c,map.getOrDefault(c,0)+1);
        }
        
        for(char c: map.keySet() )
        {
            System.out.println(c+" -" + map.get(c));
        }
       
       
        
       
           
        
    }
}
