package Streams;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.annotations.Test;

public class SectionStreams {
	
	
	//@Test
	//public  void main(String[] args) {
		// TODO Auto-generated method stub
		/**ArrayList<String> arraynames=new ArrayList<String>();
		arraynames.add("Sushma");
		arraynames.add("Sush");
		arraynames.add("Sushu");
		arraynames.add("Srikakula");
		arraynames.add("Ramu ");
		arraynames.add("Laxman");
		
		int count=0;
		for (int i=0;i<arraynames.size();i++)
		{
			String actualname=arraynames.get(i);
			if(actualname.startsWith("S"))
				count++;
		}
		System.out.println(count);
		

	}**/
@Test
public static void main(String[] args) {
		ArrayList<String> arraynames=new ArrayList<String>();
		arraynames.add("Sushma");
		arraynames.add("Sush");
		arraynames.add("Sushu");
		arraynames.add("Srikakula");
		arraynames.add("Ramu");
		arraynames.add("Laxman");
		long name=arraynames.stream().filter(s->s.startsWith("S")).count();
		System.out.println(name);
		arraynames.stream().filter(s->s.length()>4).forEach(S->System.out.println(S));
		System.out.println("------------------------------------------");
		arraynames.stream().filter(s->s.length()>4).limit(2).forEach(s->System.out.println(s));
		System.out.println("------------------------------------------");
	
		List<String> names=Arrays.asList("Dragon","Sushma", "chimpanzee", "positivity", "Selenium");
		names.stream().filter(s->s.startsWith("S")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		ArrayList<String> arraynames1=new ArrayList<String>();
		
		arraynames1.add("Sushma");
		arraynames1.add("Sush");
		arraynames1.add("Sushu");
		arraynames1.add("Srikakula");
		arraynames1.add("Ramu ");
		arraynames1.add("Laxman");
		System.out.println("------------------");
		Stream<String > newnames=Stream.concat(arraynames1.stream(),names.stream());
		newnames.sorted().forEach(s->System.out.println(s));
		System.out.println("------------------");
		List<Integer> values=Arrays.asList(3,2,2,7,5,1,9,7);
		values.stream().sorted().distinct().forEach(s->System.out.println(s));
		List<Integer> sortedValueIndex=values.stream().sorted().distinct().collect(Collectors.toList());
		System.out.println("------------------");
		System.out.println(sortedValueIndex.get(2));
		
		
		
		
		
		}
}
