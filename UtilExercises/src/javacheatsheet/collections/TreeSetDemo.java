package javacheatsheet.collections;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo { //preserves adding order, no null allowed, O(log n) runtime complexity (faster than the other sets)
    public static void main(String[] args) {
        Set<String> treeSet = new TreeSet<>();

        treeSet.add("Banana");
        treeSet.add("Apple");
        treeSet.add("Cherry");
        treeSet.add("Apple");  // Duplicate ignored

        System.out.println("TreeSet (natural order):");
        treeSet.forEach(System.out::println);
    }
}

