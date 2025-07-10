package thread_test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LambdaExpressionsThreadCreation {
	
	new Thread(() -> {
	    System.out.println("Running in a separate thread!");
	}).start();
}

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

class LambdaExampleCustomInterface {
    public static void main(String[] args) {
        // Using a lambda expression to define a MathOperation
        MathOperation addition = (a, b) -> a + b;
        MathOperation multiplication = (a, b) -> a * b;

        System.out.println(addition.operate(5, 3)); // Output: 8
        System.out.println(multiplication.operate(5, 3)); // Output: 15
    }
}


class StreamExampleFilter {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // Using a lambda to filter even numbers
        numbers.stream()
               .filter(n -> n % 2 == 0)
               .forEach(System.out::println); // Output: 2, 4
    }
}


class LambdaExampleComparatorInterface {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Charlie", "Bob");

        // Sorting with a lambda expression
        Collections.sort(names, (a, b) -> a.compareTo(b));

        System.out.println(names); // Output: [Alice, Bob, Charlie]
    }
}
}




