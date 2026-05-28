import java.util.*;
public class Main
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String st = sc.nextLine();
        char[] arr = st.toCharArray();
        Arrays.sort(arr);
        System.out.println(arr);
}
}