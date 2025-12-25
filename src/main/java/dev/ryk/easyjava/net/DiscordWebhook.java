package dev.ryk.easyjava.net;

import java.io.IOException;

public class DiscordWebhook {

    private final String url;

    public DiscordWebhook(String url) {
        this.url = url;
    }

    public void send(String content) throws IOException {
        String json = "{\"content\":\"" + content.replace("\"", "\\\"") + "\"}";
        Http.postJson(url, json);
    }
}
