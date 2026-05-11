package functions.log;

import functions.MathFunction;

public class Ln implements MathFunction {
    private final double eps;

    public Ln(double eps) {
        this.eps = eps;
    }

    @Override
    public double calculate(double x) {
        if (x <= 0) {
            return Double.NaN;
        }

        double y = (x - 1) / (x + 1);
        double y2 = y * y;
        double term = y;
        double result = term;
        int n = 1;
        int maxIterations = 100000;

        while (Math.abs(term) > eps && n < maxIterations) {
            term *= y2;
            result += term / (2 * n + 1);
            n++;
        }

        return 2 * result;
    }
}