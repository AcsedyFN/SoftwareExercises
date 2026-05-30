package javacheatsheet.interfaces;

public interface Printer {
	default void status() {
		System.out.println("Printer ready");
	}
	
	static void info() { //cant be overwritten, belongs to the interface itself. Call by Printer.info() instead.
		System.out.println("All printers must implement print()");
	}
	
}

class HPPrinter implements Printer {
	static {
		//This is a static initializer block, running once and always before the constructor.
	}
	{ //these inner curly braces are for the initializer block
	Printer.super.status(); //uses the default method of the interface. Must be within a constructor, initializer block or instance method.
	}
	
	@Override
	public void status() {
		System.out.println("Custom HP status");
		Printer.super.status(); //can still use the default behavior, even from the same overwritten method
	}
}
