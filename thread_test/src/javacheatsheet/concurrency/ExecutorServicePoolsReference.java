package javacheatsheet.concurrency;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorServicePoolsReference {
	/*
	 * Advanced topics for executor service:
	 *  
	 * 1. Constructor Parameters
	 * 		-> corePoolSize (int): minimum base size of the pool
	 * 		-> maxPoolSize (int): max pool size
	 * 		-> keepAliveTime + unit (long): time to keep and idle thread alive (only for current pool size, not base size)
	 *      -> workQueue (BlockingQueue): queue to store the tasks from which the threads fetch
	 *      -> threadFactory (ThreadFactory): the factory to use to create new threads
	 *      -> handler (RekectedExecutionHandler): callback to use when tasks submitted are rejected
	 *      
	 *      
	 * 2. Parameters for different pools:
 * 							 FiexedThreadPool | CachedThreadPool | ScheduledThreadPool | SingleThreaded
	 * 		-> corePoolSize	: constructor-arg | 0				 | constructor-arg     | 1	
	 * 		-> maxPoolSize	: =corePoolSize   | Integer.MAX_VALUE| INTEGER.MAX_VALUE   | 1
	 * 		-> keepAliveTime: 0 seconds	      | 60 seconds		 | 60 seconds 		   | 0 seconds
	 * 
	 * 
	 * 3. Queue Types:
	 * 		FiexedThreadPool 	| CachedThreadPool 		| ScheduledThreadPool | SingleThreaded		| Custom
	 * 		LinkedBlockingQueue	| LinkedBlockingQueue	| SynchronousQueue	  | DelayedWorkQueue	| ArrayBlockingQueue
	 * 		- Threads limited	| - Threads limited		| - Threads unbounded | - deals with delay	| - bounded queue
	 * 		- Tasks unbounded	| - Tasks unbounded		| - Queue with 1 slot | - and with schedule | - queue full = new thread
	 * 
	 * 4. Rejection Handler
	 * 		Policies:
	 * 			-> AbortPolicy: Submitting a new task throws RejectedExecutionException (Runtime exception)
	 * 			-> DiscardPolicy: Submitting a new task will lead to its discard if it cant be done
	 * 			-> DiscardOldestPolicy: submitting new task drops existing oldest task and new task is added to the queue
	 * 			-> CallerRunsPolicy: submitting new tasks will execute the task on the caller thread itself. Creates feedback loop if caller is busy (main thread is asked for the task)
	 */
	
	public void executeStuff() throws InterruptedException {
		ExecutorService service = Executors.newFixedThreadPool(10);
		for (int i = 0; i<100; i++) {
			service.execute(new Task());
		}
		
		for (int i = 0; i < 100; i++) {
			//can be done by writing for _> then ctrl + space much quicker
		}
		
		//initiates a shutdown:
		service.shutdown();
		
		//will throw RejectionExecutionException after shutdown:
		service.execute(new Task());
		
		//boolean to see if shutdown occured:
		service.isShutdown();
		
		//return true if all tasks are completed including those in the queue:
		service.isTerminated();
		
		//block until all tasks are completed or if timeout occurs:
		service.awaitTermination(10, TimeUnit.SECONDS);
		
		//initiate shutdown and return all queued tasks: -> completes all tasks that are running but not wait for those that are in the queue
		List<Runnable> runnables = service.shutdownNow();
	}
	
	
}
