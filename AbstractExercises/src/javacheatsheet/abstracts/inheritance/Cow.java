package javacheatsheet.abstracts.inheritance;

public class Cow extends Animal{

	public Cow(String name) {
		super(name);
	}

	@Override
	public void makeSound() {
		System.out.println("Cow sound");
		
	}

}
