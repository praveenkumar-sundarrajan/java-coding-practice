import java.util.*;

public class Main
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Character arr[] = new Character[n];
        
        for(int i =0;i<arr.length;i++)
        {
            arr[i]=sc.next().charAt(0);
        }
        Map<Character,Integer> map = new HashMap<>();
        
        for(char c : arr)
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        char res = '\0';
        for(char ch : arr)
        {
            if(map.get(ch)%2==1)
            {
                res = ch;
                break;
            }
      }
      System.out.print(res);
    }
    }