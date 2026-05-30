package javacheatsheet.abstracts.modern;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/*	Small bit on constructor types:
 *	1. Canonical constructor -> Full constructor with explicit parameters
 *	2. Compact constructor -> no parameters listed, java injects them implicitly
 *	3. No-arg constructor -> Not supported directly, all fields must be initialized if used
 *	4. Overloaded constructor -> additional custom constructors depending on the parameters passed to it 
 */

public class ModernJavaFeaturesDemo {
	
	//Optional introduction:
	public void traditionalNullCheck() {
		String name = getUserName();
		if (name != null) {
		    System.out.println("Hello, " + name);
		} else {
		    System.out.println("Hello, Guest");
		}
	}

	private String getUserName() {
		return null;
	}
	
	public void modernNullCheck() {
		Optional<String> nameOpt = Optional.ofNullable(getUserName());
		System.out.println("Hello, " + nameOpt.orElse("Guest"));
	}
	
	//var introduction (reduces the amount of text necessary to create a type declaration
	public void declare() {
		//traditional way:
		Map<String, List<Integer>> scores = new HashMap<>();
		
		//new way: (keeps type inference on the right, helps declutter.)
		var scoresWithVar = new HashMap<String, List<Integer>>();
		
	}
	
	//try-with-resources introduction (replaces manual closing with "finally")
	public void tryWith() {
		//traditional way:
		BufferedReader reader = null;
		try {
		    reader = new BufferedReader(new FileReader("file.txt"));
		    System.out.println(reader.readLine());
		} catch (IOException e) {
		    e.printStackTrace();
		} finally {
		    if (reader != null) {
		        try {
		            reader.close();
		        } catch (IOException ignored) {}
		    }
		}
		
		//new way:
		try (BufferedReader reader2 = new BufferedReader(new FileReader("file.txt"))) {
		    System.out.println(reader2.readLine());
		} catch (IOException e) {
		    e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		ModernJava mj = new ModernJava();
		mj.traditionalNullCheck();
		mj.modernNullCheck();
	}
}

//old way of creating a data class:
class Person {
    private final String name;
    private final int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String name() { return name; }
    public int age() { return age; }

    @Override
    public String toString() {
        return "Person[name=" + name + ", age=" + age + "]";
    }
}

record PersonRecord(String name, int age) { //must be defined in its own file + includes all of the above methods
	
	public PersonRecord {
		if (age < 0) throw new IllegalArgumentException("Age must be positive"); //can include a compact constructor
	}
	
	//compact constructors are only used in records. it allows to inject custom logic or validation without explicitly declaring parameters
} 

abstract class Shape { //This represents the old way, which provides an open hierarchy. Any class can extend Shape in this case
	class Circle extends Shape {}
	class Square extends Shape {}
}

//new way with sealed classes: -> this way only the classes specified via permits can extend the Shape2 class
sealed abstract class Shape2 permits abstractoDefacto.Shape2.Circle, abstractoDefacto.Shape2.Square, abstractoDefacto.Shape2.Rectangle {
	final class Circle extends Shape2 {} //only the keyword final stops further extension of classes down the line!!
	sealed class Square extends Shape2 permits CrazySquare {} //not only abstract classes, also normal classes can be sealed
	sealed class Rectangle extends Shape2 permits WeirdRectangle {} //whenever you use "sealed" it requires "permits" and for subclasses "final" or "sealed"
	final class WeirdRectangle extends Rectangle {}
	non-sealed class CrazySquare extends Square {} //the keyword "non-sealed" opens the hierarchy again, meaning this class can be extended by every class again
}



