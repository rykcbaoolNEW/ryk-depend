package dev.ryk.easyjava.net;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public final class Http {

    private Http() {}

    public static String get(String url) throws IOException {
        HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
        con.setRequestMethod("GET");

        try (BufferedReader r = new BufferedReader(
                new InputStreamReader(con.getInputStream()))) {

            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        }
    }

    public static void postJson(String url, String json) throws IOException {
        HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        try (OutputStream os = con.getOutputStream()) {
            os.write(json.getBytes());
        }

        con.getInputStream().close();
    }
}
