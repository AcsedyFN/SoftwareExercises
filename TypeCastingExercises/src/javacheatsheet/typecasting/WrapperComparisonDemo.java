package javacheatsheet.typecasting;

public class WrapperComparisonDemo {
	/*
	 * 3. Wrapper Class Conversion (Boxing/Unboxing)
	 * 3.1 Autoboxing
	 * Java automatically converts a primitive to its wrapper class
	 */
	
    public static void main(String[] args) {
        Integer a = 1000;
        Integer b = 1000;

        System.out.println("a == b: " + (a == b)); // Why false?
        /*
         * Answer: 	the number 1000 is outside of Java's internal Integer cache range
         * 			and the wrapper class type compares references and not the values.
         * 			That means a and b point to different objects, which makes them unequal.
         */

        Integer x = 100;
        Integer y = 100;

        System.out.println("x == y: " + (x == y)); // Why true?
        /*
         * Answer:	the number 100 is in the cache range [-128, 127], which means they are within
         * 			the same object.
         */
    }
}
