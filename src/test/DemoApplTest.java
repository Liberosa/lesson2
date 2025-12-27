package test;


import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;


import demo.DemoAppl;


class DemoApplTest {
    int[] numbers = {10, 20, 30, 40, 50};
    int[] single = {100};
    int[] negative = {-10, -20, -30, -40, -50};
    int[] empty = {};


    @Test
    void testSumArrayPositiveCase() {
        assertEquals(150, DemoAppl.sumArray(numbers));
        assertEquals(100, DemoAppl.sumArray(single));
        assertEquals(-150, DemoAppl.sumArray(negative));
        assertEquals(0, DemoAppl.sumArray(empty));
    }


    @Test
    void testSumArrayNegativeCase() {
        assertThrows(NullPointerException.class, () -> DemoAppl.sumArray(null));
        assertNotEquals(100, DemoAppl.sumArray(numbers));
        assertNotEquals(1, DemoAppl.sumArray(single));
        assertNotEquals(150, DemoAppl.sumArray(negative));
        assertNotEquals(100, DemoAppl.sumArray(empty));
    }


    @Test
    void testAveragePositive() {
        double avg1 = DemoAppl.average(numbers);
        double avg2 = DemoAppl.average(single);
        double avg3 = DemoAppl.average(negative);

        assertEquals(30., avg1, 0.001);
        assertEquals(100., avg2, 0.001);
        assertEquals(-30., avg3, 0.001);
    }

    @Test
    void testAverageBug() {
        double avg1 = DemoAppl.averageBug(numbers);
        double avg2 = DemoAppl.averageBug(single);

        assertTrue(
                Double.isInfinite(DemoAppl.averageBug(empty)) ||
                        Double.isNaN(DemoAppl.averageBug(empty)));
        assertThrows(NullPointerException.class, () -> DemoAppl.averageBug(null));
        assertNotEquals(20., avg1, 0.001);
        assertNotEquals(50., avg2, 0.001);
    }

    @Test
    void testMaxValue() {
        double avg1 = DemoAppl.maxValue(numbers);
        double avg2 = DemoAppl.maxValue(single);
        double avg3 = DemoAppl.maxValue(negative);

        assertEquals(50, avg1);
        assertEquals(100, avg2);
        assertEquals(-10, avg3);
        assertNotEquals(40, avg1);
        assertNotEquals(-50, avg3);
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> DemoAppl.maxValue(empty));
        assertThrows(NullPointerException.class, () -> DemoAppl.maxValue(null));
    }


}
