package functions.log;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LnTest {
    private final Ln ln = new Ln(1e-6);

    @Test
    void testLnOne() {
        assertEquals(0.0, ln.calculate(1), 1e-5);
    }

    @Test
    void testLnE() {
        assertEquals(1.0, ln.calculate(Math.E), 1e-5);
    }

    @Test
    void testLnNegative() {
        assertTrue(Double.isNaN(ln.calculate(-1)));
    }
}