package functions.trig;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CotTest {
    private final Cot cot = new Cot(1e-6);

    @Test
    void testCotPiFour() {
        double x = Math.PI / 4;
        assertEquals(1.0, cot.calculate(x), 1e-5);
    }

    @Test
    void testCotPiTwo() {
        double x = Math.PI / 2;
        assertEquals(0.0, cot.calculate(x), 1e-5);
    }

    @Test
    void testCotVsMathCot() {
        double x = 1.0;
        double expected = Math.cos(x) / Math.sin(x);
        assertEquals(expected, cot.calculate(x), 1e-5);
    }

    @Test
    void testCotNegative() {
        double x = -0.5;
        double expected = Math.cos(x) / Math.sin(x);
        assertEquals(expected, cot.calculate(x), 1e-5);
    }
}