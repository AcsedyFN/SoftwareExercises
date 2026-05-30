package javacheatsheet.typecasting;

public class InstanceofDowncastDemo {
	/*	 
	 * 2.2 Downcasting (Explicit)
	 *
	 * Casting a superclass reference back to a subclass type
	 */
	 
    public static void main(String[] args) {
        Animal3 a = new Dog3();

        if (a instanceof Dog3) {
            Dog3 d = (Dog3) a;
            d.bark();
            d.sniff();
        } else {
            System.out.println("Not a Dog");
        }
    }
}

class Animal3 {
	void noise() {
		System.out.println("Animal noise");
	}
}

class Dog3 extends Animal3 {
	void bark() {
		System.out.println("Wuff Wuff");
	}
	
	void sniff() {
		System.out.println("Sniff Sniff");
	}
}
