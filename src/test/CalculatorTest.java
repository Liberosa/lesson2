package test;

import org.junit.jupiter.api.Test;
import demo.Calculator;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void sum() {
        assertEquals(10, Calculator.sum(5, 5));
        assertEquals(0, Calculator.sum(-5, 5));
        assertEquals(-10, Calculator.sum(-5, -5));
        assertEquals(100, Calculator.sum(50, 50));
        assertNotEquals(11, Calculator.sum(5, 5));
    }

    @Test
    void sub() {
        assertEquals(0, Calculator.sub(5, 5));
        assertEquals(10, Calculator.sub(15, 5));
        assertEquals(-10, Calculator.sub(5, 15));
        assertEquals(0, Calculator.sub(-5, -5));
        assertNotEquals(5, Calculator.sub(10, 10));
    }

    @Test
    void mul() {
        assertEquals(25, Calculator.mul(5, 5));
        assertEquals(0, Calculator.mul(5, 0));
        assertEquals(-25, Calculator.mul(5, -5));
        assertEquals(25, Calculator.mul(-5, -5));
        assertNotEquals(20, Calculator.mul(5, 5));
    }

    @Test
    void div() {
        assertEquals(2.0, Calculator.div(10, 5));
        assertEquals(1.0, Calculator.div(5, 5));
        assertEquals(-2.0, Calculator.div(10, -5));
        assertEquals(0.0, Calculator.div(0, 5));

        assertEquals(2.5, Calculator.div(5, 2));
        assertEquals(3.3, Calculator.div(10, 3), 0.1);
        assertEquals(1.5, Calculator.div(3, 2));

        assertNotEquals(3.0, Calculator.div(10, 5));

        assertTrue(Double.isInfinite(Calculator.div(10, 0)));
    }
}