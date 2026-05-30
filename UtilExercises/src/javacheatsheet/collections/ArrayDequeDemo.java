package javacheatsheet.collections;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeDemo {
    public static void main(String[] args) {
        Deque<String> stack = new ArrayDeque<>();

        stack.push("A");
        stack.push("B");
        stack.push("C");

        System.out.println("ArrayDeque as stack (LIFO order):");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());  // pop() retrieves and removes from head
        }
    }
}
