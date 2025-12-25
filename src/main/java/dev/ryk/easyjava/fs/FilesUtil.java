package dev.ryk.easyjava.fs;

import java.io.*;
import java.nio.file.Files;

public final class FilesUtil {

    private FilesUtil() {}

    public static String read(File file) throws IOException {
        return Files.readString(file.toPath());
    }

    public static void write(File file, String content) throws IOException {
        file.getParentFile().mkdirs();
        Files.writeString(file.toPath(), content);
    }

    public static void copy(File from, File to) throws IOException {
        to.getParentFile().mkdirs();
        Files.copy(from.toPath(), to.toPath());
    }

    public static void delete(File file) {
        if (file.exists()) file.delete();
    }
}
