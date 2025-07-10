package package2;

public class Main2 {
	public static void main(String[] args) {
		Animal animal = new Dog(); //this is not strictly necessary, interfaces could also be used as types like this:
		Animalis animal2 = new Dog(); //in this case however, you are gonna be restricted to the methods of the interface
		
		
		if(animal instanceof Dog) { //instanceof is not needed, as it is upcasting, but for downcasting it would be right to do this
			animal.speak();
		}
		
		if(animal2 instanceof Dog) {
			animal2.speak();
			((Dog)animal2).speak(); //Downcasting, still usees the overriden method from Dog
		}
		
	}
}
