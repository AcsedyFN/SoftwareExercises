package javacheatsheet.collections;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class CustomPriorityQueueDemo<T extends Task> {
	Task task;
	
	public CustomPriorityQueueExample(Task task){
		this.task = task;
	}
	
    public static void main(String[] args) {
    	Queue<Task> pq = new PriorityQueue<>(Comparator.comparingInt(Task::getPriority));

        pq.add(new Task(30));
        pq.add(new Task(20));
        pq.add(new Task(10));
        pq.add(new Task(40));

        System.out.println("PriorityQueue (natural order):");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());  // poll() retrieves and removes head
        }
    }
}

class Task implements Comparable<Task> { //let tasks know how to compare to each other
	private int priority;
	
	public Task(int priority) {
		this.priority = priority;
	}
	
	public int getPriority() { return priority; }
	
	@Override
	public int compareTo(Task other) {
		return  Integer.compare(this.priority, other.priority);
	}
}
