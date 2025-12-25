package dev.ryk.easyjava.config;

import java.io.*;
import java.util.Properties;

public class Config {

    private final File file;
    private final Properties props = new Properties();

    public Config(File file) throws IOException {
        this.file = file;

        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }

        try (FileInputStream in = new FileInputStream(file)) {
            props.load(in);
        }
    }

    public String get(String key, String def) {
        return props.getProperty(key, def);
    }

    public int getInt(String key, int def) {
        try {
            return Integer.parseInt(props.getProperty(key));
        } catch (Exception e) {
            return def;
        }
    }

    public boolean getBool(String key, boolean def) {
        return Boolean.parseBoolean(props.getProperty(key, String.valueOf(def)));
    }

    public void set(String key, Object value) {
        props.setProperty(key, String.valueOf(value));
    }

    public void save() throws IOException {
        try (FileOutputStream out = new FileOutputStream(file)) {
            props.store(out, "EasyJava Config");
        }
    }
}
