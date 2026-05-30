package javacheatsheet.concurrency;
import java.util.concurrent.Exchanger;


public class ExchangerSpinLockDemo {
	/*
	 * Spin Lock
	 * 	-> A locking mechanism where a thread continuously retries to acquire a lock instead of immediately going into a wait state
	 * 	-> When is this used? A: When locks are expected to be released very quickly (microseconds to ms)
	 * 	-> Essentially the thread spins (loops) while checking for the lock (also called busy wait, busy loop), instead of performing a context switch
	 * 
	 * Context Switching:
	 * 	-> If a thread is blocked, it switches context
	 *  -> This is costly, because the cpu will clear registers, cache and loads new thread state and might take thousands of cycles
	 *  -----------------------------------
	 *  
	 *  
	 * Exchanger
	 *  -> is a synchronization tool for two threads to exchange data using .exchange()
	 *  -> if .exchange() is called on only 1, then the thread waits until the other also calls .exchange(), then the swap will be carried out
	 *  -> useful for buffer swapping, genetic algorithms, parallel task synchronization
	 *  -> offers timeout behavior if one thread uses exchange and the other isnt
	 *  
	 */
	
	class ExchangerExample {
	    public static void main(String[] args) {
	        Exchanger<String> exchanger = new Exchanger<>(); //instantiate exchanger object

	        Thread thread1 = new Thread(() -> {
	            try {
	                String data = "Data from Thread-1";
	                System.out.println("Thread-1 sending: " + data);
	                String received = exchanger.exchange(data);
	                System.out.println("Thread-1 received: " + received);
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        });

	        Thread thread2 = new Thread(() -> {
	            try {
	                String data = "Data from Thread-2";
	                System.out.println("Thread-2 sending: " + data);
	                String received = exchanger.exchange(data);
	                System.out.println("Thread-2 received: " + received);
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        });

	        thread1.start();
	        thread2.start();
	    }
	}

}
