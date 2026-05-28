import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String s = sc.nextLine();
	
	Map<Character,Integer> map = new TreeMap<>();
	
	for(char c:s.toCharArray())
	{
	    map.put(c,map.getOrDefault(c,0)+1);
	}
	
// 	for(Map.Entry<Character,Integer> e :map.entrySet())
// 	{
//     System.out.print(e.getKey()+""+e.getValue());
// 	?

map.forEach((key, value) -> {
    System.out.print( key + " " + value);
});


	}
}
