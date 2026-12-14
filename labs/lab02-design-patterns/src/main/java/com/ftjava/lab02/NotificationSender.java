package com.ftjava.lab02;

/** TASK 2 — Factory: callers build senders by hand with `new` + if/else spread across the codebase. */
public class NotificationSender {
    private final String channel;   // "EMAIL" | "SMS" | "SLACK"
    private final String host;
    private final int port;
    private final String apiKey;

    public NotificationSender(String channel, String host, int port, String apiKey) {
        this.channel = channel;
        this.host = host;
        this.port = port;
        this.apiKey = apiKey;
    }

    public String send(String to, String message) {
        if (channel.equals("EMAIL")) return "[EMAIL " + host + ":" + port + "] to=" + to + " msg=" + message;
        if (channel.equals("SMS")) return "[SMS key=" + apiKey.substring(0, 3) + "***] to=" + to + " msg=" + message;
        if (channel.equals("SLACK")) return "[SLACK " + host + "] #" + to + " msg=" + message;
        throw new IllegalStateException("Unknown channel " + channel);
    }
}
