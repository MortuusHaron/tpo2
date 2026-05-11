package functions.log;

import functions.MathFunction;

public class Log implements MathFunction {
    private final Ln ln;
    private final double base;
    private final double eps;

    public Log(double base, double eps) {
        this.eps = eps;
        this.base = base;
        this.ln = new Ln(eps);
    }

    public Log(Ln ln, double base, double eps) {
        this.ln = ln;
        this.base = base;
        this.eps = eps;
    }

    @Override
    public double calculate(double x) {
        if (x <= 0) {
            return Double.NaN;
        }
        return ln.calculate(x) / ln.calculate(base);
    }
}