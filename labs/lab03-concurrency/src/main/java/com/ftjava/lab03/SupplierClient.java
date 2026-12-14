package com.ftjava.lab03;

import java.util.concurrent.ThreadLocalRandom;

public interface SupplierClient {
    long quote(String productId);

    /** Fake supplier: latency in [minMs, maxMs], fails with given probability. */
    static SupplierClient fake(String name, long minMs, long maxMs, double failureRate, long price) {
        return productId -> {
            try {
                Thread.sleep(ThreadLocalRandom.current().nextLong(minMs, maxMs + 1));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            if (ThreadLocalRandom.current().nextDouble() < failureRate) {
                throw new RuntimeException(name + " unavailable");
            }
            return price;
        };
    }
}
