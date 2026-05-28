import java.util.*;
public class Main
{
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 String str = sc.nextLine();
	 String arr[] =str.split(" ");
	 Map<String,Integer> map = new HashMap<>();
	 for(String s:arr)
	 {
	     map.put(s,map.getOrDefault(s,0)+1);
	 }
	 
	 System.out.print(map);
	 
	 
	 
	}
}
