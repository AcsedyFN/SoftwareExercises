package javacheatsheet.junit.minimal;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Calculator {
    int add(int a, int b) {
        return a + b;
    }
}

public class CalculatorTest {
    @Test
    void additionReturnsSum() {
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.add(2, 3), "Addition should return the sum of two numbers");
    }
}
