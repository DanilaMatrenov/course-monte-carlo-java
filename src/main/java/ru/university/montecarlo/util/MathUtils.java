package ru.university.montecarlo.util;

public final class MathUtils {

    private MathUtils() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    public static double calculateAbsoluteError(double exactValue, double estimatedValue) {
        return Math.abs(exactValue - estimatedValue);
    }

    public static double calculateRelativeError(double exactValue, double estimatedValue) {
        if (exactValue == 0.0) {
            return 0.0;
        }

        return calculateAbsoluteError(exactValue, estimatedValue) / Math.abs(exactValue);
    }

    public static double calculateAccuracyPercent(double relativeError) {
        return (1.0 - relativeError) * 100.0;
    }

    public static double round(double value, int decimalPlaces) {
        if (decimalPlaces < 0) {
            throw new IllegalArgumentException("Decimal places must not be negative");
        }

        double factor = Math.pow(10, decimalPlaces);
        return Math.round(value * factor) / factor;
    }

    public static boolean equalsWithTolerance(double a, double b, double epsilon) {
        if (epsilon < 0.0) {
            throw new IllegalArgumentException("Epsilon must not be negative");
        }

        return Math.abs(a - b) <= epsilon;
    }

    public static double percentage(double part, double total) {
        if (total == 0.0) {
            return 0.0;
        }

        return (part / total) * 100.0;
    }
}