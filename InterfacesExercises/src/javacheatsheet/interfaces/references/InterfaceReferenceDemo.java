package javacheatsheet.interfaces.references;

public class InterfaceReferenceDemo {
	public static void main(String[] args) {
		Animal animal = new Dog(); //this is not strictly necessary, interfaces could also be used as types like this:
		Speakable speakable = new Dog(); //in this case however, you are gonna be restricted to the methods of the interface
		
		
		if(animal instanceof Dog) { //instanceof is not needed, as it is upcasting, but for downcasting it would be right to do this
			animal.speak();
		}
		
		if(speakable instanceof Dog) {
			speakable.speak();
			((Dog)speakable).speak(); //Downcasting, still uses the overriden method from Dog
		}
		
	}
}
