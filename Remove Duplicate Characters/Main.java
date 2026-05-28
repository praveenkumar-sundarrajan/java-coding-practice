import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        char[] arr = str.toCharArray();
       
        HashMap<Character,Integer> map = new HashMap<>();
        
        for(char i : arr)
        {
            map.put(i,map.getOrDefault(i,0)+1);
        }
        
        
        char result = '\0';
        for(char i : arr)
        {
            if(map.get(i)==1)
            {
                result = i;
                break;
            }
        }
        System.out.println(result);
        
        
        
    }
}
