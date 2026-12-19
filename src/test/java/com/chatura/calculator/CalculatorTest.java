package com.chatura.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(15, calc.add(10, 5));
    }

    @Test
    void subtractsTwoNumbers() {
        assertEquals(5, calc.subtract(10, 5));
    }

    @Test
    void multipliesTwoNumbers() {
        assertEquals(50, calc.multiply(10, 5));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2.0, calc.divide(10, 5));
    }

    @Test
    void dividesByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }

    @Test
    void moduliTwoNumbers() {
        assertEquals(1, calc.modulus(10, 3));
    }

    @Test
    void modulusByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> calc.modulus(10, 0));
    }
}
