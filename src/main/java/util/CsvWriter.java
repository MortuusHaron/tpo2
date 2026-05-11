package util;

import functions.MathFunction;
import java.io.PrintWriter;
import java.io.File;

public class CsvWriter {
    public void write(String filename, double from, double to, double step, MathFunction function) {
        try (PrintWriter writer = new PrintWriter(new File(filename))) {
            writer.println("X,Result");
            for (double x = from; x <= to; x += step) {
                double result = function.calculate(x);
                String resStr = Double.isNaN(result) ? "NaN" : Double.toString(result);
                writer.println(x + "," + resStr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}