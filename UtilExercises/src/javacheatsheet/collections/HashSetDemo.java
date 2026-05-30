package javacheatsheet.collections;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
	public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        
      //the print order is always the same, but this is version specific. HashSets do not have a guaranteed order, despite any order of added elements
        set.add("Apple");
        set.add("Banana");
        set.add("Cherry");
        set.add("Apple");  // Duplicate! -> not added

        System.out.println("HashSet contents:");
        set.forEach(System.out::println); //this "System.out::println" is equivalent to: "x -> System.out.println(x)", can be used if no reference is needed
        
        //sets do not define element positions, meaning there is no get(), set(), add(), remove(), indexOf() with index parameter
	}
	
}
