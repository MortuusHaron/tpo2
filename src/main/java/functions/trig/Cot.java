package functions.trig;

import functions.MathFunction;

public class Cot implements MathFunction {
    private final Sin sin;
    private final Cos cos;
    private final double eps;

    public Cot(double eps) {
        this.eps = eps;
        this.sin = new Sin(eps);
        this.cos = new Cos(eps);
    }

    public Cot(Sin sin, Cos cos, double eps) {
        this.sin = sin;
        this.cos = cos;
        this.eps = eps;
    }

    @Override
    public double calculate(double x) {
        double sinVal = sin.calculate(x);
        double cosVal = cos.calculate(x);

        if (Math.abs(sinVal) < eps || Math.abs(x % Math.PI) < eps) {
            return Double.POSITIVE_INFINITY;
        }

        return cosVal / sinVal;
    }
}