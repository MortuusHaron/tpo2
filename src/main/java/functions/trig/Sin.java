package functions.trig;

import functions.MathFunction;

public class Sin implements MathFunction {
    private final double eps;

    public Sin(double eps) {
        this.eps = eps;
    }

    @Override
    public double calculate(double x) {
        x = x % (2 * Math.PI);
        if (x > Math.PI) x -= 2 * Math.PI;
        if (x < -Math.PI) x += 2 * Math.PI;

        double term = x;
        double result = term;
        int n = 1;

        while (Math.abs(term) > eps) {
            term = -term * x * x / ((2 * n) * (2 * n + 1));
            result += term;
            n++;
        }

        return result;
    }
}