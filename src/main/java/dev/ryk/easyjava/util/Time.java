package dev.ryk.easyjava.util;

public final class Time {

    private Time() {}

    public static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {}
    }

    public static long now() {
        return System.currentTimeMillis();
    }

    public static long seconds(long s) {
        return s * 1000;
    }

    public static long minutes(long m) {
        return m * 60_000;
    }
}
