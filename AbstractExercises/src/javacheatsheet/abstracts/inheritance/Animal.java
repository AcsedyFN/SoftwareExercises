package javacheatsheet.abstracts.inheritance;

public abstract class Animal {
	private String name;
	
	public Animal(String name) {
		this.name = name;
		System.out.println("My name is: " + name + " and I am your " + getClass().getSimpleName());
	}
	
	public abstract void makeSound();
	
	public void breathe() {
		System.out.println("Inhale ... Exhale ...");
	}
	
	public static void main(String[] args) {
		Cat cat = new Cat("Sirene");
		cat.makeSound();
		
		Animal animal = cat;
		animal.makeSound();
		
		if(animal instanceof Cat) {
			Cat newCat = (Cat) animal;
			newCat.makeSound();
		}
		
		cat.breathe();
		Dog dog = new Dog("Lavi");
		dog.breathe();
		
	}
}
