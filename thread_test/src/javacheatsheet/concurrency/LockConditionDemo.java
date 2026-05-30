package javacheatsheet.concurrency;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockConditionDemo {

	private Lock lock = new ReentrantLock();
	private Condition conditionMet = lock.newCondition();
	
	public void method1() throws InterruptedException {
		lock.lock();
		try {
			conditionMet.await(); //this condition must be met by another thread to resume -> code will suspend operation here
		} finally {
			lock.unlock();
		}
	}
	
	public void method2() {
		lock.lock();
		try {
			//do some operations
			conditionMet.signal(); //signal wakes up the waiting thread, meaning the condition has been met
		} finally {
			lock.unlock();
		}
	}
	
	// ------------------------------------
	
	
	public synchronized void execute() {
		String monitor = null;
		//wait for monitor to notify
		try {
			monitor.wait();
		} catch (InterruptedException e) {
			System.err.println("Interrupted");
		}
		
		//notify thread waiting on the monitor
		monitor.notify(); //pendant for condition would be condition.signal()
		
		//notify all threads
		monitor.notifyAll(); //pendant for condition would be: condition.signalAll()
		
		
	}
	
}
