package javacheatsheet.interfaces;

public interface Swimmable {
	void swim();
}

class Duck implements Swimmable, Flyable {
	
	@Override
	public void swim() {
		System.out.println("Duck is swimming");
	}
	
	@Override
	public void fly() {
		System.out.println("Duck is flying");
	}
}