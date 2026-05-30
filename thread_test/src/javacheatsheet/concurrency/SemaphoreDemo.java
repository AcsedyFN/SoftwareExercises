package javacheatsheet.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

public class SemaphoreDemo {
	/*
	 * Semaphores in Java Concurrency
	 * 
	 * Is the best way to handle access to a restricted resource.
	 * It handles acquire requests from threads and gives them a permit to access the restricted service. If no permits are available, the threads will be blocked.
	 * After a thread is done, the thread will call a release method to signal that to the semaphore.
	 * 
	 * Other methods:
	 * tryAcquire -> try to acquire, if no permits available, then do not block
	 * tryAcquire(timeout) -> blocks for a specific amount of time
	 * availablePermits -> returns the count of permits available
	 * new Semaphore(count, fairness) -> FIFO, fairness guarantee for threads waiting the longest
	 */
	
	public static void main(String[] args) throws InterruptedException {
	    Semaphore semaphore = new Semaphore(3); // new semaphore is created with 3 available permits

	    ExecutorService service = Executors.newFixedThreadPool(50); // nThreads: 50
	    IntStream.of(1000).forEach(i -> service.execute(new Task(semaphore))); //INSPECT FURTHER ON SELENIUM EXPRESS YT

	    service.shutdown();
	    service.awaitTermination(1, TimeUnit.MINUTES); // timeout: 1
	}

	static class Task implements Runnable {
	    private final Semaphore semaphore;

	    public Task(Semaphore semaphore) {
	        this.semaphore = semaphore;
	    }

	    @Override
	    public void run() {
	        // some processing
	        semaphore.acquireUninterruptibly(); //use this form of .acquire() if you dont want to throw an interrupted exception (this can take a paramter "number of permits"
	        try {
	            // IO call to the slow service
	        } finally {
	            semaphore.release(); // Release permit back (this can release a number of permits)
	        }
	        // rest of processing
	    }
	}

}
