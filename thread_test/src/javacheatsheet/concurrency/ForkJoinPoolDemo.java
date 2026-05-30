package javacheatsheet.concurrency;
import java.util.concurrent.*;

public class ForkJoinPoolDemo extends RecursiveAction{ //recursiveaction does not return a result
	/*
	 * Using ForkJoinPool instead of ExecutorService
	 * 
	 * Difference:
	 * 	- is designed for tasks which can be split into subtasks (Fork)
	 *  - subtasks are computed individually, then it merges the results (Join)
	 *  - subtasks can run in parallel if multiple processors available
	 *  - concept of "work-stealing": each thread has its own double ended queue (deque), when a thread has no tasks left, it steals a task from another threads deque
	 *  
	 */
	

	class SumTask extends RecursiveTask<Long> { //RecursiveTask returns a result
	    private static final int THRESHOLD = 5; // Define a threshold for splitting
	    private final int[] arr;
	    private final int start, end;

	    public SumTask(int[] arr, int start, int end) {
	        this.arr = arr;
	        this.start = start;
	        this.end = end;
	    }

	    @Override
	    protected Long compute() { //compute() is an abstract class inherited from RecursiveTask or RecursiveAction
	        if (end - start <= THRESHOLD) { // Base condition: small enough to compute directly
	            long sum = 0;
	            for (int i = start; i < end; i++) {
	                sum += arr[i];
	            }
	            return sum;
	        }

	        // Fork: Split into two subtasks
	        int mid = (start + end) / 2;
	        SumTask leftTask = new SumTask(arr, start, mid);
	        SumTask rightTask = new SumTask(arr, mid, end);

	        leftTask.fork();  // Execute left task asynchronously
	        long rightResult = rightTask.compute(); // Compute right task in current thread
	        long leftResult = leftTask.join();  // Wait and get left task result

	        return leftResult + rightResult; // Join results
	    }
	}

	class ForkJoinExample {
	    public static void main(String[] args) {
	        int[] numbers = new int[20];
	        for (int i = 0; i < numbers.length; i++) {
	            numbers[i] = i + 1;
	        }

	        ForkJoinPool pool = new ForkJoinPool();

	        // Submit task using invoke()
	        SumTask task = new SumTask(numbers, 0, numbers.length);
	        long sum = pool.invoke(task);
	        
	        System.out.println("Total Sum: " + sum);

	        pool.shutdown(); // Proper shutdown
	    }
	}

	@Override
	protected void compute() {
		// TODO Auto-generated method stub
		
	}

}
