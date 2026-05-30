package javacheatsheet.concurrency;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;

public class DeadlockAvoidanceDemo {
	/*
	 * What is a Deadlock?
	 * 	- Thread A waits for a lock held by Thread B
	 *  - Thread B waits for a lock held by Thread A
	 *  - Neither of the threads can proceed, causing infinite waiting state
	 *  
	 * The timing of lock acquisition is unpredictable, because the CPU schedules threads dynamically
	 * 
	 * Circular Lock Dependency:
	 *  - A waits for B, B for C and C for A
	 *  
	 *  How to detect Deadlocks?
	 *  	- Use thread dumps: meaning to get the active threads and their states by using jstack <process_id> thread_dump.txt or kill -3 <process_id>
	 *  	- Another way is to programmatically detect deadlocks using the Java Management API
	 *  	- Timeouts for lock acquisition can also be used as done in an earlier chapter
	 *  
	 *  Some considerations:
	 *  	- Always acquire locks in the same order across different threads
	 *  	- Minimize acquiring multiple locks inside a single method (avoid nested locks)
	 *  	- If multiple locks are required for a method, better split the method logic
	 */
	
	public class DeadlockDetector {
	    public static void main(String[] args) {
	        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean(); //instantiate object used for deadlock detection
	        long[] deadlockedThreads = threadMXBean.findDeadlockedThreads(); // Detect deadlocks and push them to the array

	        if (deadlockedThreads != null) {
	            System.out.println("Deadlock detected! Threads:");
	            for (long id : deadlockedThreads) {
	                System.out.println("Thread ID: " + id);
	            }
	        } else {
	            System.out.println("No deadlock detected.");
	        }
	    }
	}
	
	public class DeadlockAvoidance {
	    private final Lock lockA = new ReentrantLock();
	    private final Lock lockB = new ReentrantLock();

	    public void method1() { //this method will try to acquire a lock and sets a timeout of 2 seconds. If a thread cant obtain a lock, then it releases the locks it holds
	        try {
	            if (lockA.tryLock(2, TimeUnit.SECONDS)) { // Try acquiring lockA
	                try {
	                    if (lockB.tryLock(2, TimeUnit.SECONDS)) { // Try acquiring lockB
	                        try {
	                            System.out.println(Thread.currentThread().getName() + " acquired both locks.");
	                        } finally {
	                            lockB.unlock();
	                        }
	                    } else {
	                        System.out.println(Thread.currentThread().getName() + " could not acquire lockB, releasing lockA.");
	                    }
	                } finally {
	                    lockA.unlock();
	                }
	            } else {
	                System.out.println(Thread.currentThread().getName() + " could not acquire lockA.");
	            }
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void main(String[] args) {
	        DeadlockAvoidance obj = new DeadlockAvoidance();
	        new Thread(obj::method1).start();
	        new Thread(obj::method1).start();
	    }
	}

	
}
