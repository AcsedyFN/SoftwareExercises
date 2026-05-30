package javacheatsheet.collections;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>(); //this by default will preserve natural order (lowest integer first)

        pq.add(30);
        pq.add(10);
        pq.add(20);
        pq.add(40);

        System.out.println("PriorityQueue (natural order):");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());  // poll() retrieves and removes head
        }
    }
}
