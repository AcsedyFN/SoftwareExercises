package javacheatsheet.typecasting;

public class UpcastingReferenceDemo {
	 /*
	  * 2. Object (Reference) Type Casting
	  * 2.1 Upcasting (Implicit)
	  * Casting a subclass object to a superclass type
	  */
	
	public static void main(String[] args) {
		Dog dog = new Dog();
		Animal animal = dog;
		animal.speak();
		System.out.println(animal.getClass());
		((Dog) animal).bark();
	}
}


class Animal {
	void speak() {
		System.out.println("Animal speaks");
	}
}


class Dog extends Animal {
	void bark() {
		System.out.println("Dog barks");
	}
}


