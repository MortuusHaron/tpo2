package functions;

import functions.trig.Cos;
import functions.trig.Cot;
import functions.trig.Sin;
import functions.log.Ln;
import functions.log.Log;

public class FunctionSystem implements MathFunction {
    private final Sin sin;
    private final Cos cos;
    private final Cot cot;
    private final Ln ln;
    private final Log log10;
    private final Log log5;
    private final Log log2;

    public FunctionSystem(double eps) {
        this.sin = new Sin(eps);
        this.cos = new Cos(eps);
        this.cot = new Cot(eps);
        this.ln = new Ln(eps);
        this.log10 = new Log(10, eps);
        this.log5 = new Log(5, eps);
        this.log2 = new Log(2, eps);
    }

    public FunctionSystem(Sin sin, Cos cos, Cot cot, Ln ln, Log log10, Log log5, Log log2) {
        this.sin = sin;
        this.cos = cos;
        this.cot = cot;
        this.ln = ln;
        this.log10 = log10;
        this.log5 = log5;
        this.log2 = log2;
    }

    @Override
    public double calculate(double x) {
        if (x <= 0) {
            double cotVal = cot.calculate(x);
            if (Double.isInfinite(cotVal)) {
                return Double.POSITIVE_INFINITY;
            }
            return Math.pow(Math.pow(cotVal, 3) * cotVal, 2);
        } else {
            double log10X = log10.calculate(x);
            double log5X = log5.calculate(x);
            double lnX = ln.calculate(x);

            double firstPart = (Math.pow(log10X - log5X, 2) - log5X) / lnX;

            double secondPart = lnX - (log10X + lnX * log5X);

            return firstPart * secondPart;
        }
    }
}