package com.ftjava.lab02;

import java.util.HashMap;
import java.util.Map;

/** TASK 6 — Singleton: this is NOT thread-safe. Prove it with a test, then fix it (≥2 approaches, explain trade-offs). */
public class ConfigRegistry {
    private static ConfigRegistry instance;
    public static int constructed = 0;
    private final Map<String, String> values = new HashMap<>();

    private ConfigRegistry() {
        constructed++;
        try { Thread.sleep(50); } catch (InterruptedException ignored) { }   // "loading config file"
        values.put("currency", "VND");
    }

    public static ConfigRegistry getInstance() {
        if (instance == null) {
            instance = new ConfigRegistry();
        }
        return instance;
    }

    public String get(String key) { return values.get(key); }
    public void put(String key, String value) { values.put(key, value); }   // hmm...
}
