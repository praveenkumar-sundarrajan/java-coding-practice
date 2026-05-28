
class Main {
    public String longestCommonPrefix(String[] strs) {
    String s = "";
    Arrays.sort(strs);
    String first = strs[0];
        String last = strs[strs.length-1];

    for(int i = 0;i<first.length(); i++)
    {
        
        if(first.charAt(i) == last.charAt(i))
        {
            s=s+first.charAt(i);
            
        }
        else
        {
            break;
        }
    }
          return s;

 }
}

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String arr[] = new String[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.next();
            }

            String res = "";
            int flag = 0;

            for (int i = 0; i < arr[0].length(); i++) {
                for (int j = 1; j < arr.length; j++) {
                    if (i >= arr[j].length() || arr[0].charAt(i) != arr[j].charAt(i)) {
                        res = arr[0].substring(0, i);
                        flag = 1;
                        break;
                    }
                }
                if (flag == 1) {
                    break;
                }
            }

            if (flag == 0) {
                res = arr[0];
            }

            System.out.println(res);
        }
    }
}