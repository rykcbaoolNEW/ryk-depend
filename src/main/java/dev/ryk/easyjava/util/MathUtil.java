package dev.ryk.easyjava.util;

public final class MathUtil {

    private MathUtil() {}

    public static int clamp(int val, int min, int max) {
        return Math.max(min, Math.min(max, val));
    }

    public static double clamp(double val, double min, double max) {
        return Math.max(min, Math.min(max, val));
    }

    public static boolean chance(double percent) {
        return Math.random() * 100 <= percent;
    }
}
