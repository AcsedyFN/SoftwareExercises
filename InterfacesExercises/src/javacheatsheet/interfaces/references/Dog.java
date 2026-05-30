package javacheatsheet.interfaces.references;

public class Dog extends Animal implements Speakable {
	
	@Override
	public void speak() {
		System.out.println("The dog speaks");
	}
}
