package javacheatsheet.interfaces.references;

public interface Speakable {
	default void speak() {
		System.out.println("The animal speaks");
	}
}
