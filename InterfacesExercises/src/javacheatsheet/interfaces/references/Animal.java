package javacheatsheet.interfaces.references;

public class Animal implements Speakable {
	
	@Override
	public void speak() {
		Speakable.super.speak();
	}
}
