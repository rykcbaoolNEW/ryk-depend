package dev.ryk.easyjava.task;

public final class Task {

    private Task() {}

    public static void async(Runnable r) {
        new Thread(r).start();
    }

    public static void delayed(Runnable r, long ms) {
        new Thread(() -> {
            try {
                Thread.sleep(ms);
            } catch (InterruptedException ignored) {}
            r.run();
        }).start();
    }
}
