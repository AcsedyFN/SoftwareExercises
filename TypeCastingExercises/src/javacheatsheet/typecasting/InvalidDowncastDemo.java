package javacheatsheet.typecasting;

class Animal4 {}

class Dog4 extends Animal4 {}

class Cat4 extends Animal4 {}

public class InvalidDowncastDemo {
    public static void main(String[] args) {
        Animal4 animal = new Cat4();  // Upcasting

//        // Unsafe downcast
//        Dog4 dog = (Dog4) animal;  // This will compile but throw ClassCastException at runtime
//        dog.toString();
        
        //Solution:
        if(animal instanceof Dog4) {
        	Dog4 dog = (Dog4) animal;
        	dog.toString();
        } else {
        	System.out.println("Animal not a dog");
        }
    }
}
