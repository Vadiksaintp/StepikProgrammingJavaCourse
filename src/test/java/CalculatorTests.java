import org.example.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTests {
    @Test
    void testAdd(){
        Calculator calculator = new Calculator();
        assertEquals(10, calculator.add(5,5), "5 + 5 should equal 10");
    }

    @Test
    void testSubstract(){
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.substract(8, 3), "8 - 3 should equal 5");
    }
    @Test
    void testMultiply(){
        Calculator calculator = new Calculator();
        assertEquals(8, calculator.multiply(4, 2), "4 * 2 should equal 8");
    }

    @Test
    void testDivision(){
        Calculator calculator = new Calculator();
        assertEquals(2, calculator.division(10, 5), "10 / 5 should equal 2");
    }

    @Test
    void testMultiplyOnZero(){
        Calculator calculator = new Calculator();
        assertEquals(0, calculator.multiply(10, 0), "Multiplying by zero gives zero");
    }

    @Test
    void testDivisionOnZero(){
        Calculator calculator = new Calculator();
        assertThrows(ArithmeticException.class, () -> calculator.division(10, 0), "Division by zero should return zero");
    }
}
