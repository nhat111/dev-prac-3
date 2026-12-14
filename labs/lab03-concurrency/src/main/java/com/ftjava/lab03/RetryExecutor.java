package com.ftjava.lab03;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * TASK 4 — Retry with a thread pool (no libraries).
 * Implement async retry: maxAttempts, exponential backoff (+ jitter), retry only when retryOn.test(ex) is true.
 * Must NOT block a pool thread while waiting between attempts (hint: ScheduledExecutorService / CompletableFuture.delayedExecutor).
 */
public class RetryExecutor {

    public <T> CompletableFuture<T> execute(Supplier<T> task, int maxAttempts, Duration initialBackoff,
                                            Predicate<Throwable> retryOn) {
        throw new UnsupportedOperationException("TODO Day 6");
    }
}
