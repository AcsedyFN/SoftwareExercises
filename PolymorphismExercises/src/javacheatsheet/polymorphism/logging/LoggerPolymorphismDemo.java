package javacheatsheet.polymorphism.logging;

public class LoggerPolymorphismDemo {
	public static void main(String[] args) {
		Logger logger = new DatabaseLogger();
		LoggerService.logMessage(logger, "This message is supposed to be logged");
		
		logger = new FileLogger();
		LoggerService.logMessage(logger, "This message is supposed to be logged");
		
		logger = new ConsoleLogger();
		LoggerService.logMessage(logger, "This message is supposed to be logged");
		
		//The enumeration implementation would look like this:
		LoggerService.logMessage(LoggerEnum.CONSOLE, "Console message");
		LoggerService.logMessage(LoggerEnum.DATABASE, "Console message");
		LoggerService.logMessage(LoggerEnum.FILE, "Console message");
	}
}
