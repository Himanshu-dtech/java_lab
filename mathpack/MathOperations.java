package mathpack;

public class MathOperations {
    public static double absolute(double x) {
        return Math.abs(x);
    }

    public static double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public static double squareRoot(double x) {
        if (x < 0) throw new IllegalArgumentException("Cannot compute square root of negative number");
        return Math.sqrt(x);
    }

    public static double cubeRoot(double x) {
        return Math.cbrt(x);
    }
}