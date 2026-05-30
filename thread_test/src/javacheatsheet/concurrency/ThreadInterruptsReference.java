package javacheatsheet.concurrency;

public class ThreadInterruptsReference {
	/*
	 * Java interrupts are a cooperative method, which means that stopping an operation requires agreement of the running thread
	 * 
	 * Syntax: someTask.interrupt(); -> this requests an interrupt of the thread
	 * 
	 * -> Check interrupt:
	 * 		if (Thread.currentThread().isInterrupted()) { something }
	 * 
	 * -> Reset the interrupt status after the interrupt flag has been set by doing the following:
	 * 		... some code ...
	 * 		Thread.interrupted(); -> this resets the interrupt flag
	 * 
	 * -> Why are interrupts needed?
	 * 		> A main thread might spawn a task thread with a long running operation, during which the main thread would like to do more things
	 * 
	 * JVM Interrupt Handling:
	 * 	- Java uses interrupts in: Object.wait(); Thread.sleep(); Thread.join();
	 * 
	 */
}
