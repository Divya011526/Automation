package Rest;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Day3 {
	@Test
	public void regular(){
        ArrayList<String> arr=new ArrayList<String>();
        arr.add("divya");
        arr.add("aditi");
        arr.add("apple");
        arr.add("junnu");
        arr.add("kuyanshi");
        int count=0;
        for(int i=0;i<arr.size();i++){
            String acname=arr.get(i);
            if(acname.startsWith("a"))
            {
                count++;
            }
        }
        System.out.println(count);
             
    }

	@Test
	public void Stream() {
		ArrayList<String> arr=new ArrayList<String>();
        arr.add("divya");
        arr.add("aditi");
        arr.add("apple");
        arr.add("junnu");
        arr.add("kuyanshi");
        long count=arr.stream().filter(s->s.startsWith("a")).count();
        System.out.println(count);
        //print all names 
       arr.stream().filter(s->s.length()>3).forEach(s->System.out.println(s));
       arr.stream().filter(s->s.length()>3).limit(2).forEach(s->System.out.println(s));
	}
	
	@Test
	public void StreamMap() {
		ArrayList<String> arr=new ArrayList<String>();
        arr.add("deepu");
        arr.add("divi");
        arr.add("sai");
        arr.add("gagan");
        arr.add("meri");

		//java.util.stream.Stream.of("divya","navya","junnu","chinnu").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	List<String> names=Arrays.asList("divya","bhavya","junnu","chinnu");
	names.stream().filter(s->s.endsWith("a")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	java.util.stream.Stream<String> newStream =java.util.stream.Stream.concat(arr.stream(), names.stream());
	//newStream.sorted().forEach(s->System.out.println(s));
	boolean flag=newStream.anyMatch(s->s.equalsIgnoreCase("junnu"));
	System.out.println(flag);
	Assert.assertTrue(flag);
	
	}
	
	@Test
	public void Streamcollect() {
		List<String> ls=java.util.stream.Stream.of("divya","navya","chinnu","mummu").filter(s->s.endsWith("u")).map(s->s.toUpperCase())
		.collect(Collectors.toList());
		System.out.println(ls.get(1));
		List<Integer> values=Arrays.asList(3,5,3,5,6,9,6,9,0,1,2,3);
		List<Integer> values1=values.stream().distinct().collect(Collectors.toList());
		System.out.println(values1.get(2));
	}
	
	
}


