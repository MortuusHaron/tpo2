package functions;

import functions.FunctionSystem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

class EdgeCaseTest {

    private final FunctionSystem system = new FunctionSystem(1e-6);

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testZeroPoint() {
        double result = system.calculate(0);
        assertTrue(Double.isInfinite(result) || Double.isNaN(result));
    }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testPiHalf() {
        double result = system.calculate(Math.PI / 2);
        assertTrue(Double.isFinite(result));
    }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testNegativePiHalf() {
        double result = system.calculate(-Math.PI / 2);
        assertTrue(Double.isFinite(result));
    }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testSmallPositive() {
        double result = system.calculate(1e-10);
        assertTrue(Double.isFinite(result));
    }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testSmallNegative() {
        double result = system.calculate(-1e-10);
        assertTrue(Math.abs(result) > 1e9 || Double.isNaN(result));
    }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testLargeValues() {
        double result = system.calculate(1e10);
        assertTrue(Double.isFinite(result) || Double.isNaN(result));
    }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testNegativeLargeValues() {
        double result = system.calculate(-1e10);
        assertTrue(Double.isFinite(result) || Double.isNaN(result));
    }
}