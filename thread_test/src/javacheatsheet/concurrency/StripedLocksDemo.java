package javacheatsheet.concurrency;
import com.google.common.util.concurrent.Striped; //use guava library for simplicity, no need to do your own implementation
import java.util.concurrent.locks.Lock;

public class StripedLocksDemo {
	/*
	 * If you want to make sure that only one thread accesses an element at a time, then you use locks, however, if you have 1000 elements,
	 * traditionally you would need 1000 locks. This would lead to too much memory consumption, therefore one lock should be used for multiple 
	 * elements at a time. This can be done with a class named Striped
	 * 
	 */
	
	
	//no matter how many bag instances there are, the locks used will always be among those 10 specified locks
	private Striped<Lock> stripedLocks = Striped.lock(10); //the integer represents the total number of locks
	
	public void update(Bag bag) {
		Lock lock = stripedLocks.get(bag.getId()); //acquires a lock for the bag object
		lock.lock();
		if (!bag.hasBlueCandy()) {
			bag.add(new Candy("blue"));
		}
		lock.unlock();
	}
	
	
}
