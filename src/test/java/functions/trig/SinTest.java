package functions.trig;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SinTest {
    private final Sin sin = new Sin(1e-6);

    @Test
    void testSinZero() {
        assertEquals(0.0, sin.calculate(0), 1e-5);
    }

    @Test
    void testSinPiHalf() {
        assertEquals(1.0, sin.calculate(Math.PI / 2), 1e-5);
    }
}