package javacheatsheet.polymorphism.logging;

//enums can implement interfaces, but cant extend classes or be the superclass to another
//enums can also not extend other enums, reason being that enums implicitly extend java.lang.Enum<E> and in Java you can only extend one class
public enum LoggerEnum implements Logger { //the implementation of Logger forces the enum to have all methods of the interface at least once
	
    CONSOLE {
        @Override
        public void log(String message) {
            System.out.println("Console Logger: " + message);
        }
    },
    FILE {
        @Override
        public void log(String message) {
            System.out.println("File Logger: " + message + " (Simulated file write)");
        }
    },
    DATABASE {
        @Override
        public void log(String message) {
            System.out.println("Database Logger: " + message + " (Simulated DB write)");
        }
    };

    public abstract void log(String message); //having the abstract method here instead of the interface implementation forces the enum to implement the method
    										  //for each constant once, making it stricter
}
