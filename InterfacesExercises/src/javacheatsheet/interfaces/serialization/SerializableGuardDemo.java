package javacheatsheet.interfaces.serialization;

import java.io.Serializable;

public class SerializableGuardDemo {
	public static void main(String[] args) {
		Logger log = new Logger();
		
		if(!(log instanceof Serializable)) { //Inverted on purpose for the demo; remove the negation for production checks.
			log.log();
		} else {
			throw new NotLoggableException( // breaks the program, since the exception isn't caught. This needs a try/catch block
				"Cannot log because the class \"" + log.getClass().getSimpleName() + "\" is not serializable"
			);		
		}
		
		//better example:
		try {
			if(log instanceof Serializable) {
				log.log();
			} else {
				throw new NotLoggableException( // breaks the program, since the exception isn't caught. This needs a try/catch block
					"Cannot log because the class \"" + log.getClass().getSimpleName() + "\" is not serializable"
				);		
			}
		} catch (NotLoggableException e){
			System.out.println("Exception caught as: " + e);
		}
		
		
	}
}

class Logger { //the behavior above is determined by the implementation of Serializable as enforced in the if/else condition
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void log() {
		System.out.println("I logged that stuff");
	}
}

class NotLoggableException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NotLoggableException(String error) {
		super(error);
	}
}