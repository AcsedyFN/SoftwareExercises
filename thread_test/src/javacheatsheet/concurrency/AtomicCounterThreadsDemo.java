package javacheatsheet.concurrency;

import java.util.concurrent.atomic.AtomicInteger;


/*
 * Key takeaway: In this class you find the initialization syntax to create threads. It also highlights what will happen if multiple threads are trying to run
 * the same method. Without proper handling the output would be an unexpected or invalid value. In order to solve this, the method in question needs to be
 * declared using the "synchronized" keyword to allow only one thread at a time. Another way is to use, in this particular example, the AtomicInteger, which
 * also handles concurrent operations. Another such data type is "ConcurrentHashMap" and there are many others
 * 
 * There is a visibility problem for threads, where a change in the first thread will not affect the second thread. For this problem to be solved, the keyword
 * "volatile" needs to be used for the related data type, which will be changed. The volatile keyword doesn't solve the problem for the integer, since that
 * is a synchronization problem, for which the earlier synchronized keyword needs to be used.
 * 
 * volatile -> used for Flags
 * AtomicInteger/AtomicLong -> used for counters
 * AtomicReference -> used for Caches, non-blocking algorithms
 */
class Counter{
	AtomicInteger count = new AtomicInteger();
	public void increment() {
		count.incrementAndGet();
	}
}

public class AtomicCounterThreadsDemo {
	public static void main(String[] args) throws Exception{
		Counter c = new Counter();
		
		Thread t1 = new Thread(new Runnable() {
			public void run() {
				for(int i=1;i<=1000; i++) {
					c.increment();
				}
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			public void run() {
				for(int i=1;i<=1000; i++) {
					c.increment();
				}
			}
		});
		
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println(c.count);
		
	}
}
