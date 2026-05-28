import java.util.*;
public class Main
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String st = sc.nextLine();
        char c = sc.next().charAt(0);
        StringBuilder s = new StringBuilder();
        
        for(int i=0;i<st.length();i++)
        {
            if(st.charAt(i)!=c){
            s.append(s.charAt(i));  
        }
        System.out.println(s.toString());
        
        }
        
}