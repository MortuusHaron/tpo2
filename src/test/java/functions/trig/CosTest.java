package functions.trig;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CosTest {
    private final Cos cos = new Cos(1e-6);

    @Test
    void testCosZero() {
        assertEquals(1.0, cos.calculate(0), 1e-5);
    }

    @Test
    void testCosPi() {
        assertEquals(-1.0, cos.calculate(Math.PI), 1e-5);
    }

    @Test
    void testCosPiHalf() {
        assertEquals(0.0, cos.calculate(Math.PI / 2), 1e-5);
    }

    @Test
    void testCosTwoPi() {
        assertEquals(1.0, cos.calculate(2 * Math.PI), 1e-5);
    }

    @Test
    void testCosVsMathCos() {
        double x = 1.5;
        assertEquals(Math.cos(x), cos.calculate(x), 1e-5);
    }
}