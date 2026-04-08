package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorLogicTest {

    private CalculatorLogic logic;

    @BeforeEach
    void setUp() {
        logic = new CalculatorLogic();
    }

    @Test
    void testAddition() {
        assertEquals(10.0, logic.calculate(4, 6, "+"));
    }

    @Test
    void testSubtraction() {
        assertEquals(3.0, logic.calculate(7, 4, "-"));
    }

    @Test
    void testMultiplication() {
        assertEquals(20.0, logic.calculate(4, 5, "*"));
    }

    @Test
    void testDivision() {
        assertEquals(4.0, logic.calculate(8, 2, "/"));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> logic.calculate(5, 0, "/"));
    }

    @Test
    void testInvalidOperator() {
        assertThrows(IllegalArgumentException.class, () -> logic.calculate(5, 3, "^"));
    }
}
