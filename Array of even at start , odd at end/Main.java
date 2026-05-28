import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    
	    Scanner sc = new Scanner(System.in);
	    int a =sc.nextInt();
	    int[] arr = new int[a];
	    int even=0;
	    int odd=arr.length-1;
	    
	     for(int i=0; i<arr.length; i++)
	    {
            arr[i] = sc.nextInt();
        }
	        
	        while(even<odd)
	        {
	            if(arr[even]%2==0)
	            {
	                even++;
	                
	            }
	            
	            else if(arr[odd]!=0)
	            {
	                odd--;
	            }
	            else
	            {
	                int t = arr[even];
	                arr[even] = arr[odd];
	                arr[odd] = t;
	                even++;
	                odd--;
	            }
	            
	        }
	         
	    for(int i=0;i<arr.length;i++)
	    {
		System.out.println(arr[i]);
	    }
	          
	    }
	   
	}
