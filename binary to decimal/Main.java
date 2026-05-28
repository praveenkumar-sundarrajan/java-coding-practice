

import java.util.*;
public class Main
{
	public static void main(String[] args) {
		int num=1010;
		long sum=0;
		int i=0;
		while(num!=0)
		{
		    int d=num%10;
		    sum=sum+(int)(d*(2^i));
		    num/=10;
		    i++;
		    
		}
		System.out.print(sum);
	}
}
