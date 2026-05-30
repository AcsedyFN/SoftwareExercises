package javacheatsheet.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceMemoryModelDemo {
	
	/*
	 * JAVA MEMORY MODEL IN 10 MINUTES (JMM)
	 * 
	 * Out of order execution:
	 * 1. In a series of operations a variable might be accessed multiple times and stored multiple times. If there is no dependency on other variables, then the compiler will be able to
	 * optimize the amount of operations by performing all operations related to that variable before storing it again
	 * 
	 * Field Visibility:
	 * 1. SIDENOTE: L1 cache is memory set aside for one processor core, L2 for two processors, L3 for four processors (shared memory)
	 * 2. Use volatile keyword to make sure the shared cache is updated
	 * 
	 * 
	 * 
	 * 
	 * FIXED THREAD POOL:
	 * EXECUTOR SERVICE_
	 * Submit tasks using ExecutorService
	 * -> create a thread pool: ExecutorService
	 * -> initiate all threads with submit task for loop. the threads will have a queue (blocking queue) which will be available to the threads to fetch the next task
	 * 
	 * 
	 * IF your processor has only 4 cores, then the ideal pool size would be 4. if you have too many threads(tasks), then the cpu will not allocate enough time for each, due to time based split
	 * But in waiting stage you can have more threads (IO intensive tasks)
	 * ----------------------------------------------------------------------------
	 * 
	 * CACHED THREAD POOL:
	 * 1. Doesn't have a fixed number of threads and also no queue
	 * 2. The queue is replaced by a synchronized queue, which only holds one task at a time
	 * 3. If the task can't be allocated to a running thread, which for the cached thread pool will create a new thread
	 * 4. If thread idle for more than 60 seconds it will be killed
	 * 5. Syntax ExecutorService service = new Executors.newCachedThreadPool();
	 * 
	 * ----------------------------------------------------------------------------
	 * 
	 * SCHEDULED THREAD POOL:
	 * 1. Stores all tasks you submitted in a delay queue (the queue is based on the time delays associated with the submitted tasks, not the order of addition)
	 * 2. Syntax: 
	 * 		service.schedule(new Task(), 10, SECONDS) -> task runs after 10 second delay
	 * 		service.scheduleAtFixedRate(new Task(), 15, 10, SECONDS) -> task runs after 15 seconds for the first time, then at a period of 10 seconds
	 * 		service.scheduleAtFixedDelay(new Task(), 15, 10, TimeUnit.SECONDS) -> task runs after 15 seconds for the first time and then always 10 seconds after the previous task completes
	 * 
	 * ----------------------------------------------------------------------------
	 * 
	 * SINGLE THREADED EXECUTOR:
	 * 1. Use if you want to ensure that task 1 is always run before task 2 and so on (in sequential manner)
	 * 2. Syntax: service.execute(new Task())
	 * 3. If multiple threads submit tasks to the executor, only one thread will run tasks at a time
	 * 4. If the single thread dies due to exception or failure, the executor will create a new thread to ensure continued execution
	 * */
	public static void main(String[] args) {
		ExecutorService service = Executors.newFixedThreadPool(10); //this creates a thread pool with 10 threads
		for(int i=0; i<100; i++) {
			service.execute(new Task());
		}
		System.out.println("Thread Name: " + Thread.currentThread().getName());
	}

	

}

class Task implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Thread Name: " + Thread.currentThread().getName());
	}
	//do something
}
