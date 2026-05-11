package functions.log;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LogTest {
    private final Log log10 = new Log(10, 1e-6);
    private final Log log2 = new Log(2, 1e-6);

    @Test
    void testLog10One() {
        assertEquals(0.0, log10.calculate(1), 1e-5);
    }

    @Test
    void testLog10Ten() {
        assertEquals(1.0, log10.calculate(10), 1e-5);
    }

    @Test
    void testLog2One() {
        assertEquals(0.0, log2.calculate(1), 1e-5);
    }

    @Test
    void testLog2Two() {
        assertEquals(1.0, log2.calculate(2), 1e-5);
    }

    @Test
    void testLog10Negative() {
        assertTrue(Double.isNaN(log10.calculate(-1)));
    }

    @Test
    void testLogVsMathLog() {
        double x = 5.0;
        double expected = Math.log(x) / Math.log(10);
        assertEquals(expected, log10.calculate(x), 1e-5);
    }

    @Test
    void testLog2VsMathLog() {
        double x = 8.0;
        double expected = Math.log(x) / Math.log(2);
        assertEquals(expected, log2.calculate(x), 1e-5);
    }
}