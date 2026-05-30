package javacheatsheet.collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo { //it preserves the order in which the elements were added (that is the whole difference)
    public static void main(String[] args) {
        Set<String> set = new LinkedHashSet<>();

        set.add("Banana");
        set.add("Apple");
        set.add("Cherry");
        set.add("Apple");  // Duplicate ignored
        set.add(null);     // One null allowed (since no duplicates can exist)

        System.out.println("LinkedHashSet contents (insertion order preserved):");
        set.forEach(System.out::println);

        System.out.println("Contains 'Cherry': " + set.contains("Cherry"));

        set.remove("Banana");
        System.out.println("After removing 'Banana':");
        set.forEach(System.out::println);

        set.clear();
        System.out.println("Is empty? " + set.isEmpty());
    }
}
