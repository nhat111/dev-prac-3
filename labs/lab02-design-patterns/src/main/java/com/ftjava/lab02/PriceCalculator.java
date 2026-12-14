package com.ftjava.lab02;

import java.math.BigDecimal;

/**
 * TASK 4 — Decorator: we need optional logging, caching and "round to 1000 VND" on top of the base calculator,
 * in ANY combination. Current approach = subclass explosion (see below). Fix it.
 */
public class PriceCalculator {
    public BigDecimal calculate(String productId, int qty) {
        BigDecimal unit = switch (productId) {
            case "P001" -> new BigDecimal("12500");
            case "P002" -> new BigDecimal("99900");
            default -> new BigDecimal("1000");
        };
        return unit.multiply(BigDecimal.valueOf(qty));
    }
}

class LoggingPriceCalculator extends PriceCalculator { /* TODO: they planned this... */ }
class CachingPriceCalculator extends PriceCalculator { /* ...and this... */ }
class LoggingCachingPriceCalculator extends PriceCalculator { /* ...and this. 3 features = 7 subclasses? */ }
