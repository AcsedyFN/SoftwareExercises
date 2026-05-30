package javacheatsheet.interfaces.diamond;

public interface ConflictingInterfaceA {
	default void show() {
		System.out.println(4+5);
	}
}
