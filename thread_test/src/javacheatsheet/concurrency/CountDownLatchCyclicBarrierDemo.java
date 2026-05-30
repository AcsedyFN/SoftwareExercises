package javacheatsheet.concurrency;
import java.util.concurrent.Phaser;

public class CountDownLatchCyclicBarrierDemo {
	/*
	 * CountDownLatch:
	 *  - used to make a thread wait until other threads complete their tasks
	 *  - initialized with a count
	 *  - each dependent service decrements the latch using countDown() after task completion
	 *  - the main thread calls .await(), meaning it blocks until the count reaches zero
	 *  - one-time use, meaning it can't be reset or reused
	 *  
	 *  
	 * CyclicBarrier:
	 *  - used when multiple threads wait for each other before proceeding
	 *  - initialized with a count
	 *  - each thread calls .await() and waits until all required threads arrived
	 *  - when all threads arrived, they proceed together in parallel
	 *  - it is reusable (in cycles)
	 *  
	 *  
	 * Phaser: 
	 *  - more flexibility than the first two options
	 *  - can be used as both, CountDownLatch and CyclicBarrier
	 *  - threads call .arrive() when done with task
	 *  - threads call .arriveaAndAwaitAdvance() when waiting for others before proceeding
	 *  - new threads can register dynamically using register() and bulkRegister() - meaning registering a single new thread or multiple new threads at once
	 *  - the cycles of synchronization are tracked
	 *   
	 */
	

	class PhaserRegistrationExample {
	    public static void main(String[] args) throws InterruptedException {
	        Phaser phaser = new Phaser(1); // Start with 1 registered party (main thread) -> initialized with value of number of parties to register

	        for (int i = 1; i <= 3; i++) {
	            Thread t = new Thread(new Worker(phaser), "Worker-" + i);
	            phaser.register(); // Each worker registers dynamically
	            t.start();
	            Thread.sleep(500); // Simulating staggered task arrival
	        }

	        // Main thread deregisters and allows worker threads to continue
	        phaser.arriveAndDeregister();
	    }

	    static class Worker implements Runnable {
	        private final Phaser phaser;

	        public Worker(Phaser phaser) {
	            this.phaser = phaser;
	        }

	        @Override
	        public void run() {
	            System.out.println(Thread.currentThread().getName() + " registered and working...");
	            try { Thread.sleep(1000); } catch (InterruptedException e) {}

	            phaser.arriveAndDeregister(); // Task done, deregistering
	            System.out.println(Thread.currentThread().getName() + " finished and deregistered.");
	        }
	    }
	}
	
	class PhaserSynchronizationExample {
	    public static void main(String[] args) {
	        Phaser phaser = new Phaser(3); // Synchronizing 3 threads: meaning they all need to be there for the phaser to advance to the next phase

	        for (int i = 1; i <= 3; i++) {
	            new Thread(new Worker(phaser), "Worker-" + i).start();
	        }
	    }

	    static class Worker implements Runnable {
	        private final Phaser phaser;

	        public Worker(Phaser phaser) {
	            this.phaser = phaser;
	        }

	        @Override
	        public void run() {
	            System.out.println(Thread.currentThread().getName() + " reached Phase " + phaser.getPhase());
	            phaser.arriveAndAwaitAdvance(); // Synchronization point (barrier)

	            System.out.println(Thread.currentThread().getName() + " moving to next phase...");
	        }
	    }
	}


}
