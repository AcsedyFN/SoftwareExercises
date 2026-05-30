package javacheatsheet.exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class NestedTryCatchDemo {
	//private static final var br = new BufferedReader(new InputStreamReader(System.in)); //not allowed as field declaration to use var, only use locally
	private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	public static void inputNumbers() {
		
		/*
		 * Note:
		 * In this block of code I felt strongly that catching different general exceptions with the same custom exception is making it difficult to trace the reason
		 * and therefore I would discourage it. Also, it needs a catch block on the inner and on the outer layer, since an exception thrown inside a catch block
		 * cannot be caught by that same block layer.
		 */
		try {
			System.out.println("a: ");
			int a = Integer.parseInt(br.readLine());
			System.out.println("b: ");
			int b = Integer.parseInt(br.readLine());
			
			try {
				
				if(a%b != 0) { //custom logic to throw an exception
					throw new DivisibilityException(a, b);
				} else if (b == 1 || b == a) {
					throw new DivisibilityException("You can really do that by yourself, why are you dividing??"); //showcases custom message as input to constructor
				}
				
				System.out.println(a/b);
				
			} catch (ArithmeticException e) {
				throw new DivisibilityException(a, b, e); //throwing a custom exception based on the arithmetic exception (exception chaining) with Throwable parameter
			} catch (DivisibilityException e) {
				System.out.println(e.getMessage());
				inputNumbers();
			}
			
		} catch (NumberFormatException e) {
			System.out.println("Try again.");
			inputNumbers();
		} catch (IOException e) {
			System.out.println("Try again.");
			inputNumbers();
		} catch (DivisibilityException e) {//the exception thrown by the inner block in ArithmeticException gets caught here
			System.out.println(e.getCause()); //the cause can now be found, since it was handed as a reference through the instance of ArithmeticException
			inputNumbers();
		}
	}
	
	public static void main(String[] args) throws WeirdStuffHappeningException { //is a checked exception and therefore requires to be caught or the method to declare that it throws it, otherwise not compilation.
		System.out.println("Hello");
		MultiTryCatch.inputNumbers();
		try {
			throw new UbiquitousException();
		} catch (UbiquitousException u) {
			System.out.println("Omnipresent is a better word than " + u.getClass().getSimpleName().replaceAll("Exception", "")); //prints out class name
		}
		if(true) throw new WeirdStuffHappeningException();
	}
	
}

final class DivisibilityException extends RuntimeException { //this exception class manages two different general exceptions, which is generally not a good idea
	private static final long serialVersionUID = 1L;
	
	//the use of super(...) in this case is to hand the arguments to the RuntimeException class. Which accepts nothing or String message and/or Throwable cause
	
	public DivisibilityException(int a, int b, Throwable t) { //this one can only be used if throwing the custom exception occured due to a regular exception
		super("Division of " + a + " and " + b + " not possible if b = 0", t); //the regular exception will then be handed as a Throwable to the constructor
	}
	
	public DivisibilityException(int a, int b) {
		super("The division of " + a + " with " + b + " is not possible without rest, try another number!");
//		message(); -> the custom or general exception class shouldn't also print the message, hand it to the RuntimeException class instead!
	}
	
	public DivisibilityException(String message) {
		super(message);
	}
	

//	private void message() { //not best practice, use RuntimeException to print the message
//		System.out.println("The division of " + a + " with " + b + " is not possible without rest, try another number!");
//	}
}

final class WeirdStuffHappeningException extends Throwable { //not recommended to use Throwable (checked) here, rather use Exception (checked) or RuntimeException (unchecked)
	
	//the difference between checked and unchecked is, that checked is used for expected, recoverable problems and unchecked for programming bugs or logic errors,
	//meaning that the unchecked exceptions aren't meant to be caught, they are meant to identify bugs in need of fixing
	{ System.out.println("Who called me? Is there weird stuff happening? Must've been a coincidence..."); } 
	private static final long serialVersionUID = 1L;

}

final class UbiquitousException extends Exception {
	private static final long serialVersionUID = 1L;
	//no implemented behavior
}

