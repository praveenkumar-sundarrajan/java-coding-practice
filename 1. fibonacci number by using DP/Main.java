/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int n=sc.nextInt();
    int[] dp = new int[n];
    
    dp[0]=0;
    dp[1]=1;
    for(int i=2;i<n;i++)
    {
        dp[i] = dp[i-1]+dp[i-2];
        
    }
    for(int i=0;i<dp.length;i++)
    {
        System.out.print(dp[i]+" ");
    }
	}
}
