package javacheatsheet.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {
	public static void main(String[] args) {
		ArrayList<String> myArr = new ArrayList<String>();
		
		//array lists have a default initial capacity of 10 and then have to enlarge themselves, this is critical to performance, so set it if you know it would be higher than that
		myArr.ensureCapacity(100); 
		
		myArr.add("Ralf");
		myArr.add("Hans");
		myArr.add("Werner");
		myArr.add("Wilhelm");
		myArr.add("Socrates");
		
		for (String s : myArr) {
			System.out.println(s);
		}
		
		System.out.println("");
		
		myArr.addFirst("Julian");
		
		for (String s : myArr) {
			System.out.println(s);
		}
		
		System.out.println("");
		
		myArr.removeFirst();
		
		for (String s : myArr) {
			System.out.println(s);
		}
		
		System.out.println("");
		
		myArr.forEach(s -> System.out.println(s)); //easy way to use for-each with lambda on the array, can be done with each type implementing Iterable
		
		System.out.println("");
		
		if(myArr.iterator().hasNext()) System.out.println(myArr.iterator().next()); //consumes the first element and prints it
		myArr.iterator().forEachRemaining(s -> {if("Hans".equals(s)) System.out.println(s + " is cool"); }); //checks each REMAINING element for the condition
		
		System.out.println();
		myArr.iterator().next(); //each call to the iterator method creates a new iterator starting at the beginning! The iterator must be held in object
		Iterator<String> iter = myArr.iterator(); //this is is the proper instantiation of an iterator, now after next() and calling again it will point to 2nd
		while(iter.hasNext()) iter.forEachRemaining(s -> System.out.println("Moin " + s));
		
		System.out.println("");
		if(!myArr.subList(2, 4).isEmpty()) {
			
			//"Primitives, boxed types and any types which have final fields or return new objects from getters and setters." -> means nothing changes
			myArr.subList(2, 4).iterator().forEachRemaining(s -> s.toUpperCase()); 
			
			myArr.subList(2, 4).forEach(s -> System.out.println(s));
		}
		
		List<String> reversedArr = myArr.reversed(); //creates an immutable view of the array in reversed order (can't use .reversed() without List instance)
		
		myArr.sort(Comparator.naturalOrder()); //use Comparator to establish a specific order in the list
		
		//this can be written, since the comparison inside Comparator.compare(a, b) expects as a return value of less than, greater than or equal for the sorting logic:
		myArr.sort((a, b) -> a.length() - b.length()); // .sort() can be called for any mutable list types, not List<E> (or other immutable list types)
		
//		myArr.spliterator() //only use when you want to split a list into parts, which will then be processed in parallel (MARK FOR LATER)
		
		String[] convert = myArr.toArray(new String[0]); //you can put 0 as length of the array as toArray internally checks the correct length!
	
		ArrayList<String> newArr = new ArrayList<>(Arrays.asList(convert)); //conversion from array to list/arraylist
		
	}
}
