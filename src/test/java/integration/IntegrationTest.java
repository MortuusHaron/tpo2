package integration;

import functions.FunctionSystem;
import functions.log.Ln;
import functions.log.Log;
import functions.trig.Cos;
import functions.trig.Cot;
import functions.trig.Sin;
import util.CsvWriter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IntegrationTest {
    @Test
    void testFullSystem() {
        double eps = 1e-6;
        FunctionSystem system = new FunctionSystem(eps);
        CsvWriter writer = new CsvWriter();

        writer.write("system_full.csv", -10, 10, 0.1, system);
    }

    @Test
    void testIntegrationStepByStep() {
        Sin sin = new Sin(1e-6);
        assertEquals(1.0, sin.calculate(Math.PI/2), 1e-5);

        var cos = new Cos(sin, 1e-6);
        assertEquals(0.0, cos.calculate(Math.PI/2), 1e-5);

        Cot cot = new Cot(sin, cos, 1e-6);
        assertEquals(0.0, cot.calculate(Math.PI/2), 1e-5);

        Ln ln = new Ln(1e-6);
        assertEquals(1.0, ln.calculate(Math.E), 1e-5);

        Log log10 = new Log(ln, 10, 1e-6);
        assertEquals(1.0, log10.calculate(10), 1e-5);

        FunctionSystem system = new FunctionSystem(sin, cos, cot, ln, log10, new Log(5, 1e-6), new Log(2, 1e-6));
        assertTrue(Double.isFinite(system.calculate(2.0)));
    }
}