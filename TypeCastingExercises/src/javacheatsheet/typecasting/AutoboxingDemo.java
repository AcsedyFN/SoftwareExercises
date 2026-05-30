package javacheatsheet.typecasting;

public class AutoboxingDemo {
	/*
	 * 3. Wrapper Class Conversion (Boxing/Unboxing)
	 * 3.1 Autoboxing
	 * Java automatically converts a primitive to its wrapper class
	 */
	
    public static void main(String[] args) {
        // Step 1: Declare a primitive int
        int number = 42;

        // Step 2: Autobox the int into an Integer (Java does this automatically)
        Integer boxedNumber = number;

        // Step 3: Print both values
        System.out.println("Primitive int: " + number);
        System.out.println("Boxed Integer: " + boxedNumber);
        
        double d = 23.0;
        Double boxedDouble = d;
        System.out.println(d);
        System.out.println(boxedDouble);
        
        char ch = 'B';
        Character boxedChar = ch;
        System.out.println(ch);
        System.out.println(boxedChar);
        
        boolean b = true;
        Boolean boxedBool = b;
        System.out.println(b);
        System.out.println(boxedBool);
        
    }
}
