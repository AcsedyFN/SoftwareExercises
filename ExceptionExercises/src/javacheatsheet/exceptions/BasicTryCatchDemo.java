package javacheatsheet.exceptions;

public class BasicTryCatchDemo {
	//this class showcases the use of basic try catch logic to illustrate common exception catching behavior
	private static final int a = 2;
	private static final int b = 0;

	public static Integer myTryWithException() { //this method uses the general Exception class to catch the error
		try {
			return a/b;
		} catch (Exception e) { //using this general class is discouraged, because it could swallow logical errors
			System.out.println("You tried to divide by zero");
			System.out.println(e.getClass()); //little trick to get the specific exception and to later replace the catching class with that specific one
			return null;
		} finally {
			System.out.println("Thank you for dividing and catching a Throwable today");
		}
	}
	
	public static Integer myTryWithThrowable() { //don't need to use this in all probability
		//extra:
		try {
			return a/b;
		} catch (Throwable t) { //Throwable is even the super class to Exception and would also catch errors, which are usually severe problems and shouldn't be caught!
			System.out.println("You tried to divide by zero");
			System.out.println(t.getClass());
			return null;
		} finally {
			System.out.println("Thank you for dividing and catching an Exception today");
		}
	}
	
	public static Integer myTryWithExceptionClassMethods() {
		
		try {
			int a = '!'; //doesn't throw an exception, because it is implicitly type casted in new java logic
			System.out.println(a); //prints out the ordinal value
			
			/* Integer i = 'A'; -> interestingly this won't compile, but the first two methods will still run, meaning that the old .class file is used.
			 * This happens because Eclipse compiles the code as an "incremental compilation" (means only changed code is recompiled, the rest stays the same)
			 */
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		return null;
	}
	
	public static void main(String[] args) {
		BasicTryCatch.myTryWithException();
		BasicTryCatch.myTryWithThrowable();
		BasicTryCatch.myTryWithExceptionClassMethods();
	}
}
