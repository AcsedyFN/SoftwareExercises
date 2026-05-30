package javacheatsheet.polymorphism.overloading;

public class MethodOverloadingDemo {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
    
    int subtract(int a, int b) {
    	return a - b;
    }
    
    int subtract(int a, int b, int c) { //method has the same name, but accepts a different amount of parameters, leading to compile-time polymorphism.
    	return a - b - c;
    }
    
    
    //idea to use varargs:
    public double calcArgs(String...args) { //accepts a variable amount of arguments
		//this can be done for every type, or if it is unknown, then via Object... args
    	
    	if (args.length < 3 || args.length % 2 == 0) {
            throw new IllegalArgumentException("Invalid input: requires at least 3 items and odd number of elements.");
        }

        double result = parseNumber(args[0]);

        for (int i = 1; i < args.length; i += 2) { //used to iterate over the whole thing
        	
        	
        	//args is internally saved as an array in the form String[] args = {...}
        	//this means we can iterate over the arguments like an array:
            String operator = args[i];
            double nextNumber = parseNumber(args[i + 1]);

            switch (operator) { //assign specific behavior to the String input
                case "+":
                    result += nextNumber;
                    break;
                case "-":
                    result -= nextNumber;
                    break;
                case "*":
                    result *= nextNumber;
                    break;
                case "/":
                    if (nextNumber == 0) throw new ArithmeticException("Division by zero");
                    result /= nextNumber;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operator: " + operator);
            }
        }

        return result;
    }

    private double parseNumber(String s) {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number: " + s);
        }
    }

    public static void main(String[] args) {
        MethodOverloadingDemo calc = new MethodOverloadingDemo();
        System.out.println(calc.add(2, 3));
        System.out.println(calc.add(2.5, 3.5));
        System.out.println(calc.add(1, 2, 3));
        System.out.println(calc.calcArgs("10", "+", "5", "*", "2"));
    }
}
