package javacheatsheet.generics;

public class GenericClassDemo<T> { //the <T> part makes this class a generic class, the 'T' is the type parameter -> a placeholder for a type, it can hold n type parameters
	private T value;
	public void set(T val) {value = val;}
	public T get() {return value;}
	
	public static void main(String[] args) {
		var stringBox = new BoxGeneric<String>();
		var intBox = new BoxGeneric<Integer>(); //notice the use of Integer instead of int, since generics need the reference type, not primitive
		
		stringBox.set("Hello");
		System.out.println(stringBox.get());
		
		intBox.set(23); //this is an int value (primitive), but it gets autoboxed internally 
						//(-> generics are implemented into Java for backwards compatibility by using type erasure, meaning that the primitive type does not exist at runtime. During compilation the value is autoboxed)
		System.out.println(intBox.get());
		
		BoxGeneric.print("This is a great paper"); //calls the print() method with a String
		BoxGeneric.print(500); //calls the print() method with an Integer
	}
	
	public static <E> void print(E paper) { //you might not need an entire class to be a generic, a method could suffice. Notice it can be static or not.
		System.out.println(paper);
	}
	
	public static <A> void print(A[] papers) { //when specified as an array like that, it will accept an array of any type
		for (A a : papers) {
			System.out.println(a);
		}
	}
}
