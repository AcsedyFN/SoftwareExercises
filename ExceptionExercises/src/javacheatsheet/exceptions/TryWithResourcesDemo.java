package javacheatsheet.exceptions;

public class TryWithResourcesDemo implements AutoCloseable {
	public static AdvancedExceptions ae;
/*
 * ✅ Advanced Level
9. Exception Chaining

Task: Create a custom exception and use initCause() or constructor chaining to embed another exception.

Exception e = new Exception("Top Level");
e.initCause(new NullPointerException("Cause"));

10. Try-With-Resources

Task: Open a file using BufferedReader and use try-with-resources to read lines safely. Handle IOException.
11. Propagating Exceptions

Task: Write 3 methods: A calls B, B calls C. C throws an exception. Propagate it back to A and handle it there.
12. Rethrowing an Exception

Task: Catch an exception, log it, and rethrow it to the calling method.
13. Catching Multiple Exceptions in One Block (Java 7+)

Task: Try parsing a string and dividing numbers. Catch both NumberFormatException and ArithmeticException in one catch block.

catch (NumberFormatException | ArithmeticException e) {
    e.printStackTrace();
}

14. Suppressed Exceptions

Task: In try-with-resources, trigger an exception both in the try and close() method of AutoCloseable. Print suppressed exceptions.
 */
	
    @Override
    public void close() {
    	 ae = null;
    }
	
	public void whatsExcepted() throws MyException {
		throw new MyException("You are exceptional"); //uncaught exception
		
//		try { //marked as being unreachable
//			//empty for learning purpose
//		} catch (MyException e) {
//			e.getMessage();
//		} finally {
//			System.out.println("This does not happen");
//		}
	}
	
	public static void main(String[] args) {
		Caller call = new Caller();
		call.myCall(); 
	} 
}

final class Caller {
	public void myCall() { //the exception is going up to this caller method, since the method call was from inside this try catch block, which Java searches.
		try (AdvancedExceptions ae = new AdvancedExceptions()){
			ae.whatsExcepted();
		} catch (MyException e) {
			e.getMessage();
		}
	}
}

final class MyException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public MyException(String message) {
		super(message);
	}
} //empty exception class
