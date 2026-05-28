// xample
// Input:
// n = 5
// Binary:
// 5 → 101
// Flip bits:
// 101 → 010
// Output:
// 2

import java.util.*;
public class Main
{
	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int k = Integer.toBinaryString(n).length();
    int mask = (int)Math.pow(2,k);
    System.out.print(n^(mask-1));
	}
}
