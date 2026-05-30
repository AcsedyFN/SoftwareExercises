package javacheatsheet.concurrency;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Lambdas, functional interfaces, streams, and comparator usage.
 */
public class LambdaAndStreamsDemo {

    public static void main(String[] args) {
        new Thread(() -> System.out.println("Running in a separate thread!")).start();

        MathOperation addition = (a, b) -> a + b;
        MathOperation multiplication = (a, b) -> a * b;
        System.out.println("Addition: " + addition.operate(5, 3));
        System.out.println("Multiplication: " + multiplication.operate(5, 3));

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("Even numbers:");
        numbers.stream().filter(n -> n % 2 == 0).forEach(System.out::println);

        List<String> names = Arrays.asList("Alice", "Charlie", "Bob");
        Collections.sort(names, (a, b) -> a.compareTo(b));
        System.out.println("Sorted names: " + names);
    }

    @FunctionalInterface
    interface MathOperation {
        int operate(int a, int b);
    }
}
