import java.util.*;
public class Main
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String st = sc.nextLine();
        String[] arr = st.split("[, ]+");
        int c=0;
        for(int i=0;i<arr.length;i++)
        {
            c++;
            
        }
        System.out.println(c);
        
        }
        
}
| Count Words in Sentence       | Easy           | `"I love Java"` → `3`                    