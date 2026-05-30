package javacheatsheet.concurrency;

public class DataRaceVisibilityReference {
	/*
	 * 	Data Race:
	 * 		-> Multiple threads access shared variable at the same time
	 * 		-> At least one thread is writing, no synchronization
	 * -> Solution: use volatile or atomic variables
	 * 
	 * -> Java guarantees atomic writes for 32-bit primitive types
	 * -> For data types long and double, which have 64-bit, the writes are not guaranteed to be atomic, so partial writes may occur (word tearing)
	 * 			-> Solution: use volatile for atomic writes to long and double data types
	 * 			-> Better alternative: use AtomicLong or AtomicDouble
	 * 
	 * 	
	 *  Race Conditions:
	 *  	-> Definition: The program's behavior depends on the timing and interleaving of threads
	 *  	-> Focus: Logical errors (unexpected program state)
	 *  	-> Common fix: synchronized blocks, such as ReentrantLock
	 *  
	 *  1. Check and Update Race Condition
	 *  	-> occurs when a thread checks a condition, then updates a value, but another thread modifies it in between
	 *  	-> Ex.: thread 1 and 2 check if a book is available at the same time, then it returns true and two books are given out, leading to incorrect state
	 *  
	 *  2. Read and Update Race Condition
	 *  	-> occurs when reading a value, modifying it and writing it back is not atomic
	 *  	-> Ex.: Counters will read, modify and write and if two threads do that for the same variable, the process is not atomic
	 *  	-> Solution: Ensure atomicity by using AtomicInteger and for the variable created with that the method .incrementAndGet() or acquire a lock on the increment operation
	 *  	
	 *  How to avoid race conditions?
	 *  	-> use synchronized or locks
	 *  	-> use atomic variables
	 *  	-> use concurrent collections (ConcurrentHashMap instead of HashMap, CopyOnWriteArrayList instead of ArrayList)
	 *  	-> use volatile for simple reads and writes
	 *  	-> use higher level concurrency utilities (ExecutorService, CountDownLatch, CyclicBarrier, Phaser)
	 *  
	 */
}
