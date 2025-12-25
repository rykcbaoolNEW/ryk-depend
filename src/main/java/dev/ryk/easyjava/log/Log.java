package dev.ryk.easyjava.log;

import java.time.LocalTime;

public final class Log {

    private Log() {}

    private static void out(String level, String msg) {
        System.out.println(
                "[" + LocalTime.now() + "][" + level + "] " + msg
        );
    }

    public static void info(String msg) {
        out("INFO", msg);
    }

    public static void warn(String msg) {
        out("WARN", msg);
    }

    public static void error(String msg) {
        out("ERROR", msg);
    }

    public static void debug(String msg) {
        out("DEBUG", msg);
    }
}
