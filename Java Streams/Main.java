import java.util.*;
import java.util.stream.Stream;
import java.util.stream.IntStream;

import java.util.stream.Collectors;
public class Main
{
	public static void main(String[] args) {
		List<String> name = Arrays.asList("don","don","mom");
		//Stream creations 
		Stream<String> name1 = name.stream();
		name1.forEach(System.out::println);
		
     	int num[] = {4,5,6,7};
        IntStream n = Arrays.stream(num);
     	n.forEach(System.out::println);
     	
     	
     	Stream<String> name2 = Stream.generate(() -> "hello").limit(3); //how many times
		name2.forEach(System.out::println);
		
		
		//terminal operations
		
			List<String> peyar = Arrays.asList("don","don","mom");//filter by given condition
		List<String> filternames = peyar.stream()
		                        .filter(i -> i.startsWith("d"))
		                        .collect(Collectors.toList());
		System.out.println(filternames);
     	
     	
     	
     	List<Integer> numbers = Arrays.asList(2,3,3,1);
     	
     		List<Integer> dis = numbers.stream()//distinct element
     		                              .distinct().collect(Collectors.toList());
     		                              System.out.println(dis);
     		
     		List<Integer> sort = numbers.stream()//sorted
     		                              .sorted().collect(Collectors.toList());
     		                              System.out.println(sort);
     		                              
     		                              
     		 //terminal operations
     		 long count = numbers.stream().count();//count the element
     		System.out.println(count);
     		
     		int sum =numbers.stream().reduce(0, Integer::sum);
     			System.out.println(sum);
     			
     			
     			List<Integer> mom = List.of(1, 2, 3);
                mom.stream().map(n1-> n1 * 10).forEach(	System.out::println);
     			
     			
     			
     	
	}
}
