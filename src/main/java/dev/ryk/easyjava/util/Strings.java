package dev.ryk.easyjava.util;

public final class Strings {

    private Strings() {}

    public static boolean isEmpty(String s) {
        return s == null || s.isEmpty();
    }

    public static String color(String s) {
        if (s == null) return null;
        return s.replace("&", "§");
    }

    public static String repeat(String s, int times) {
        return s.repeat(Math.max(0, times));
    }
}
