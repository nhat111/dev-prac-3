package com.ftjava.lab03;

import java.util.ArrayList;
import java.util.List;

/**
 * TASK 3 — Async: fetch best price from 3 suppliers. Today it's sequential (~600–2600 ms).
 * Requirements:
 *  - call suppliers concurrently (CompletableFuture with an explicit executor — which one? platform pool or virtual threads?)
 *  - overall deadline 800 ms: suppliers that don't answer in time are ignored
 *  - a failing supplier must not fail the whole request
 *  - if NO supplier answers → return Optional.empty() (or a fallback — your choice, justify it)
 */
public class PriceAggregator {

    private final List<SupplierClient> suppliers;

    public PriceAggregator(List<SupplierClient> suppliers) { this.suppliers = suppliers; }

    public long bestPrice(String productId) {
        List<Long> prices = new ArrayList<>();
        for (SupplierClient s : suppliers) {
            prices.add(s.quote(productId));     // blocking, may throw, may be very slow
        }
        return prices.stream().mapToLong(Long::longValue).min().orElseThrow();
    }
}
