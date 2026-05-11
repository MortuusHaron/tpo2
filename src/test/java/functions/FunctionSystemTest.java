package functions;

import functions.trig.Cos;
import functions.trig.Cot;
import functions.trig.Sin;
import functions.log.Ln;
import functions.log.Log;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class FunctionSystemTest {

    @Mock private Sin sinMock;
    @Mock private Cos cosMock;
    @Mock private Cot cotMock;
    @Mock private Ln lnMock;
    @Mock private Log log10Mock;
    @Mock private Log log5Mock;
    @Mock private Log log2Mock;

    @InjectMocks private FunctionSystem system;

    @BeforeEach
    void setUp() {
        reset(sinMock, cosMock, cotMock, lnMock, log10Mock, log5Mock, log2Mock);
    }

    @Test
    void testLeftBranchWithMocks() {
        double x = -1.0;
        when(cosMock.calculate(x)).thenReturn(0.5403);
        when(cotMock.calculate(x)).thenReturn(-0.6421);

        double result = system.calculate(x);
        double expected = Math.pow(-0.6421, 8);
        assertEquals(expected, result, 0.001);
    }

    @Test
    void testRightBranchWithMocks() {
        double x = 2.0;
        double lnVal = 0.6931471805599453;
        double log10Val = 0.3010299956639812;
        double log5Val = 0.43067655807339306;
        double log2Val = 1.0;

        when(lnMock.calculate(x)).thenReturn(lnVal);
        when(log10Mock.calculate(x)).thenReturn(log10Val);
        when(log5Mock.calculate(x)).thenReturn(log5Val);
        when(log2Mock.calculate(x)).thenReturn(log2Val);

        double result = system.calculate(x);

        double firstPart = (Math.pow(log10Val - log5Val, 2) - log5Val) / lnVal;
        double secondPart = lnVal - (log10Val + lnVal * log5Val);
        double expected = firstPart * secondPart;

        assertEquals(expected, result, 0.1);
    }

    @Test
    void testCriticalPointAtMinusPi() {
        double x = -3.14159;
        when(cotMock.calculate(x)).thenReturn(Double.POSITIVE_INFINITY);
        when(cosMock.calculate(x)).thenReturn(-1.0);

        double result = system.calculate(x);
        assertTrue(Double.isInfinite(result));
    }

    @Test
    void testCriticalPointAtMinusOnePointFive() {
        double x = -1.5;
        when(cosMock.calculate(x)).thenReturn(0.0707);
        when(cotMock.calculate(x)).thenReturn(-0.0709);

        double result = system.calculate(x);
        assertEquals(0.0, result, 1e-5);
    }

    @Test
    void testCriticalPointAtZero() {
        double x = 0.0;
        when(cotMock.calculate(x)).thenReturn(Double.POSITIVE_INFINITY);
        when(cosMock.calculate(x)).thenReturn(1.0);

        double result = system.calculate(x);
        assertTrue(Double.isInfinite(result) || Double.isNaN(result));
    }
}