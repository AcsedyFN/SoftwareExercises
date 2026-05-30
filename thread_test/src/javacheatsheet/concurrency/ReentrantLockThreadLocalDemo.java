package javacheatsheet.concurrency;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;  //only one thread can acquire a lock and unlock it again. this is done for concurrency control
import java.util.concurrent.locks.ReentrantReadWriteLock; //difference between ReentrantLock and ReadWriteLock -> one thread at a time for ReentrantLock and one writer thread at a time
																																					//or multiple reader threads at a time for ReadWriteLock

/*
 * What is ThreadLocal? > Use case 1: Per thread instances of objects for memory efficiency and thread-safety. This way one object can be processed per thread, instead of doing 1 object per task
 * Use case 2: per thread context (everything involved in a flow will be known by the thread) ... ??? Watch ThreadLocal in Java by Defog Tech
 */

public class ReentrantLockThreadLocalDemo {
	private static final int stuff2 = 4;
	private static final int stuff3 = 45;
	private static final int stuff = 2;
	
	private ReentrantReadWriteLock lockB = new ReentrantReadWriteLock(); //setup for the read write lock, they are used for read methods and write methods
	private ReentrantReadWriteLock.ReadLock readLock = lockB.readLock();
	private ReentrantReadWriteLock.WriteLock writeLock = lockB.writeLock(); //can also have queues and it behaves a bit different, such that the read threads first finish from the queue and then write is done
	
	private static ReentrantLock lock = new ReentrantLock(); // can be constructed with boolean true, making the lock a fair lock -> once lock is acquired the other threads go in a queue, the longest wait time
																//lock will be chosen for the next lock (First Come First Serve)
																//the unfair lock would choose the lock that currently tries to acquire the lock (faster method)
	
	public static void main(String[] args) {
		//The following code is equivalent:
		
		//newer Java versions: (lambda expressions)
		new Thread(() -> { //Lambda expressions are a short way to implement a functional interface. A functional interface has only one abstract method (Single Abstract Method interface -> SAM)
							//You can see the different ways of using lambda expressions in the LambdaExpressionsThreadCreation class
							//Conclusion: This syntax can be used, since Thread implements a functional interface Runnable, which only has one method run(), meaning we can shorten this by using "->"
							//The syntax for lambda expressions is (paramters) -> {Body}
			try {
				processStuff(stuff);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}).start();
		
		
		new Thread(() -> { //this shows the implementation of the ReentrantLock feature for single access to a shared resource
			lock.lock(); //It is the same as synchronized, but sync is implicit and locks are explicit (have to create extra variable for it)
			try {
				processStuff(stuff2);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			lock.unlock(); //locks can be acquired in any order and released in any order and must not be released in the same method, gaining more flexibility over synchronized    
		}).start();
		
		
		new Thread(() -> {
			try {
				processStuff(stuff3);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}).start();
		
		//Older Java versions: (anonymous inner class)
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					processStuff(stuff);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}).start();
		
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					processStuff(stuff2);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}).start();
		
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					processStuff(stuff3);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}).start();
		
		
	}
	private static int processStuff(int stuff) throws InterruptedException {
		boolean lockAcquired = lock.tryLock(5, TimeUnit.SECONDS); //tries to acquire the lock within five seconds, if nothing happens, then do not block the thread, if yes, then access resource
		
		//tryLock doesn't honor fairness, only if the timeout parameters is specified as 0 seconds
		
		if (lockAcquired) {//do something)
			try {
				//something
			} finally {
				lock.unlock();
			}
		} else {
			//do something else if the lock couldn't be acquired within the specified amount of time if specified
		}
		return stuff+4;
	}
}
