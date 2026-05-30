package javacheatsheet.polymorphism.logging;

public class DatabaseLogger implements Logger {
	@Override
	public void log(String message) {
		System.out.println("The following message will be logged: " + message);
		System.out.println("Message logged in database");
	}
}
