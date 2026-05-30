package javacheatsheet.polymorphism.logging;

public class LoggerService {
	
	public static void logMessage(Logger logger, String message) {
		logger.log(message);
	}
	
	public static void logMessage(LoggerEnum logger, String message) {
		logger.log(message);
	}
}
