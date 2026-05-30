package javacheatsheet.typecasting;

public class UnboxingDemo {
	/*
	 * 3. Wrapper Class Conversion (Boxing/Unboxing)
	 * 3.1 Autoboxing
	 * Java automatically converts a primitive to its wrapper class
	 */
	
    private static Boolean one;

	public static void main(String[] args) {
        Integer a = 5; // Autoboxing
        int b = a;     // Unboxing

        System.out.println("Integer object (a): " + a);
        System.out.println("Primitive int (b): " + b);

        // Modify b and reassign to Integer (autobox again)
        b += 10;
        a = b;

        System.out.println("Updated Integer object (a): " + a);
        
        one = true;
        boolean two = one;
        System.out.println("Boxed boolean: " + one + "\nUnboxed boolean: " + two);
        
        try {
        	one = null;
        	two = one;
        } catch (Exception e) {
        	System.err.println("Assignment not possible");
        }
    }
}
