package javacheatsheet.interfaces.diamond;

public interface ConflictingInterfaceB {
	default void show() {
		System.out.println(5+6);
	}
}
