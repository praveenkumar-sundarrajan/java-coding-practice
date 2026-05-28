// Input
// 3 4
// 0 1 1 0
// 1 1 1 1
// 0 0 1 0
// Output
// 2
import java.util.*;

public class Main
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
        
        int[][] arr = new int[r][c];
        
        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }
        
        int max = 0, res = -1;
        
        for(int i = 0; i < r; i++)
        {
            int co = 0;
            for(int j = 0; j < c; j++)
            {
                if(arr[i][j] == 1)
                    co++;
            }
            
            if(co > max)
            {
                max = co;
                res = i + 1;   // row number starting from 1
            }
        }
        
        if(res != -1)
            System.out.print(res);
        else
            System.out.println("Empty");
    }
}