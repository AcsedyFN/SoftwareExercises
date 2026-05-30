package javacheatsheet.typecasting;

import java.util.ArrayList;
import java.util.List;

public class AutoboxingCollectionsDemo {
	/*
	 * 3. Wrapper Class Conversion (Boxing/Unboxing) 3.1 Autoboxing Java
	 * automatically converts a primitive to its wrapper class
	 */

	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<>();

		// Autoboxing: primitives are automatically converted to Integer
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);

		// Print list
		for (Integer num : numbers) {
			System.out.println("Number: " + num);
		}

		/*
		 * why List and not ArrayList, if it will eventually be an ArrayList anyway? ->
		 * because List is an interface and ArrayList a concrete class implementing that
		 * interface in the OOP principles it is written that you should
		 * "program to an interface, not an implementation" this makes code more
		 * versatile and easier to expand to new data types later without rewriting all
		 * variable types
		 */
		List<Double> doubleList = new ArrayList<>();
		
		doubleList.add(32.4);
		doubleList.add(4.3);
		
		for (Double num : doubleList) {
			System.out.println("Double boxed: " + num);
		}
		
		List<Boolean> booleanList = new ArrayList<>();
		
		booleanList.add(true);
		booleanList.add(true);
		booleanList.add(null);
		
		for (Boolean bool: booleanList) {
			System.out.println("Boolean boxed: " + bool);
		}
		
		try {
			boolean testBool = booleanList.get(2);
			System.out.println(testBool);
		} catch (Exception e) {
			System.err.println("Assignment not possible");
		}
	} 
}
