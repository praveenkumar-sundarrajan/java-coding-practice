// Question 6 :

// Jack is always excited about sunday. It is favourite day, when he gets to play all day. And goes to cycling with his friends. 

// So every time when the months starts he counts the number of sundays he will get to enjoy. Considering the month can start with any day, be it Sunday, Monday…. Or so on.

// Count the number of Sunday jack will get within n number of days.

//  Example 1:

// Input 

// mon-> input String denoting the start of the month.

// 13  -> input integer denoting the number of days from the start of the month.

// Output :

// 2    -> number of days within 13 days.

// Explanation:

// The month start with mon(Monday). So the upcoming sunday will arrive in next 6 days. And then next Sunday in next 7 days and so on.

// Now total number of days are 13. It means 6 days to first sunday and then remaining 7 days will end up in another sunday. Total 2 sundays may fall within 13 days.

import java.util.*;

public class Main
{
	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String str = sc.next();
    int w = -1;
    if(str.equals("mon"))  w= 6;
    else if(str.equals("tues")) w = 5;
    else if(str.equals("wed")) w=4;
    else if(str.equals("thurs")) w =3;
    else if(str.equals("fri"))w=2;
    else if(str.equals("sat"))w=1;
      else if(str.equals("sun"))w=0;
      
      int c=0;
      if(n>w)
      {
          c=1;
          n=n-(w+1);
          c=c+n/7;
          
      }
      System.out.print(c);
    

	}
}
