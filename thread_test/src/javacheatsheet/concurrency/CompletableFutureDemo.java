package javacheatsheet.concurrency;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureDemo {
	/*
	 * Java asynchronous programming
	 * 
	 * -> The problem it solves is that if a thread is expensive in computation and involves blocking IO operations, then the scalability is limited.
	 *    Take for example a future.get, which will wait until the value is provided. Therefore new threads need to be created for that.
	 *    
	 * -> Solution: Non blocking IO (NIO)
	 * 	  
	 * 
	 * -> WebServlet 3.1 is possible for many concurrent operations
	 * 
	 * -> @RestController for Spring Reactive Programming ... Take a closer look at those
	 * 
	 * CompletableFuture might not be the right option if your business logic is very complex
	 * It provides more options, such as:
	 * 	.thenCombine() and similar
	 * 
	 * Use React if your business logic is complex
	 */
	
	
	public static void main(String[] args) {
		Integer[] employeeIds = null; 
		
		//This is called Callback chaining: (similar to JS):
		for (Integer id : employeeIds) { //the main thread will not stop with the following setup:
			CompletableFuture.supplyAsync(() -> fetchEmployee(id)) //supply the employee id asynchronously
			.thenApplyAsync(employee -> fetchTaxRate(employee)) //perform each step asynchronously (don wait for any one future value to be ready
			.thenApplyAsync(taxRate -> calculateTax(taxRate))
			.thenAcceptAsync(taxValue -> sendEmail(taxValue));
		}
		
		//IOBound operations:
		for (int i = 0; i < 100; i++) {
			
			ExecutorService cpuBound = Executors.newFixedThreadPool(4);
			ExecutorService ioBound = Executors.newCachedThreadPool();
			
			Integer id;
			CompletableFuture.supplyAsync(() -> fetchEmployee(id), ioBound) //the operation will be performed on another executor service
			.thenApplyAsync(employee -> fetchTaxRate(employee)) 
			.exceptionally(e -> new FailedOrder()) //error handling with a failedorder object
			.thenApplyAsync(taxRate -> calculateTax(taxRate), cpuBound) //this operation depends on the number of processors for the number of threads that can take it
			.thenAcceptAsync(taxValue -> sendEmail(taxValue));
		}
		
	}	
	
	
	private static Object sendEmail(Object taxValue) {
		// TODO Auto-generated method stub
		return null;
	}

	private static Object calculateTax(Object taxRate) {
		// TODO Auto-generated method stub
		return null;
	}

	private static Object fetchTaxRate(Employee employee) {
		// TODO Auto-generated method stub
		return null;
	}

	private static Employee fetchEmployee(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	class Employee {
		//some stuff
	}
}
