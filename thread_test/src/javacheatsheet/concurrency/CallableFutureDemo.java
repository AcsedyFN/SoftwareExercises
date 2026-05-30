package javacheatsheet.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFutureDemo {
	/*
	 * Callables and Futures:
	 * 
	 * -> Callable is used to return something after a task is run, as opposed to Runnable, which is an interface using a void method, making returns impossible 
	 */
	
	
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService service = Executors.newFixedThreadPool(10);
		
		List<Future> allFutures = new ArrayList<>(); //create a list to hold all the future values created
		
		for (int i = 0; i < 100; i++) {
			//before we used service.execute() to submit runnable tasks, now we need to use this for callable:
			Future<Integer> future = service.submit(new Task()); //to accept the return variable a Future<Integer> is used
			allFutures.add(future); //store them in the arraylist (this will create 100  placeholders for 100 tasks)
		}
		
		//you can perform other operations while waiting for the future integer default variable to be filled with the integer result of the callable task
		//... ...
		//... ... if() ... some operation
		
		//store the result in an integer _> the future.get is a blocking operation and waits till a value is ready if the other operations were finished too quickly
		Integer result = future.get();
		
		
		System.out.println("Thread name: " + Thread.currentThread().getName());
		
		
		//other useful methods:
		future.cancel(false); //may interrupt if running set to false
		
		//returns true if task was cancelled:
		future.isCancelled();
		
		//returns true if task is completed (successful or otherwise)
		future.isDone();
	}
	
	
	static class Task implements Callable<Integer> {
		@Override
		public Integer call() throws Exception {
			return new Random().nextInt();
		}
	}
	
	
	
}
