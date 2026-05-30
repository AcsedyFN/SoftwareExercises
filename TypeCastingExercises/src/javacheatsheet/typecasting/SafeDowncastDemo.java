package javacheatsheet.typecasting;

/*	 
 * 2.2 Downcasting (Explicit)
 *
 * Casting a superclass reference back to a subclass type
 */

class Animal2 {
    void speak() {
        System.out.println("Animal speaks");
    }
}

class Dog2 extends Animal2 {
    void bark() {
        System.out.println("Dog barks");
    }
}

public class SafeDowncastDemo {
    public static void main(String[] args) {
        Animal2 a = new Dog2();  // Upcasting
        a.speak();             // Works

        Dog2 d = (Dog2) a;       // ✅ Safe downcast
        d.bark();              // Works

        Animal2 justAnimal = new Animal2();
        
        try {
        	Dog2 wrongDog = (Dog2) justAnimal; // ❌ ClassCastException
        	wrongDog.bark();                 // Crashes here
        	
        } catch (ClassCastException e) {
        	System.out.println(e);
        }
    }
}


