package dev.ryk.easyjava.util;

public final class Validate {

    private Validate() {}

    public static void notNull(Object obj, String msg) {
        if (obj == null) throw new IllegalArgumentException(msg);
    }

    public static void isTrue(boolean condition, String msg) {
        if (!condition) throw new IllegalStateException(msg);
    }
}
