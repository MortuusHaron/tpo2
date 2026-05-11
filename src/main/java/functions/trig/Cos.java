package functions.trig;

import functions.MathFunction;

public class Cos implements MathFunction {
    private final Sin sin;
    private final double eps;

    public Cos(double eps) {
        this.eps = eps;
        this.sin = new Sin(eps);
    }


    public Cos(Sin sin, double eps) {
        this.sin = sin;
        this.eps = eps;
    }

    @Override
    public double calculate(double x) {
        return sin.calculate(Math.PI / 2 - x);
    }
}