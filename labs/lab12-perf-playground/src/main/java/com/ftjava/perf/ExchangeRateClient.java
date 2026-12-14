package com.ftjava.perf;

import org.springframework.stereotype.Component;

@Component
class ExchangeRateClient {
    private long lastFetch;
    private long cachedRate;

    /** Pretends to call a remote FX API (300ms). "Cached" for 1s. */
    public synchronized long rate(String ccy) {
        long now = System.currentTimeMillis();
        if (now - lastFetch > 1_000) {
            sleep(300);
            cachedRate = 25_000;
            lastFetch = now;
        }
        sleep(50); // "audit call" to another system, still inside the lock
        return cachedRate;
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
