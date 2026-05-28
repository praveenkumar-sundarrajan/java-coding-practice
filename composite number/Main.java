import java.util.*;
public class Main
{
	public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    
    int t=0,sum=0;
    int d=a;
   while(a>0)
   {
       int fact=1;
       t=a%10;
       for(int i =1;i<=t;i++){
        fact=fact*i;
        
       
       }
       sum+=fact;
      a =a/10;
       
   }
   if(d==sum){
   System.out.println("Strong number");
   }
   else{
       System.out.println("not a strong number");
   }

	}
}
