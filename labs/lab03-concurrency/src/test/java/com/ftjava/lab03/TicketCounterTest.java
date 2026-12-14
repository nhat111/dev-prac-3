package com.ftjava.lab03;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.RepeatedTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;

import static org.assertj.core.api.Assertions.assertThat;

class TicketCounterTest {

    @Disabled("Enable on Day 6: it should FAIL before your fix and PASS after")
    @RepeatedTest(20)
    void neverOversells() throws Exception {
        var counter = new TicketCounter(100);
        var start = new CountDownLatch(1);
        try (var pool = Executors.newFixedThreadPool(32)) {
            for (int i = 0; i < 1000; i++) {
                pool.submit(() -> { start.await(); return counter.buy(); });
            }
            start.countDown();
        }
        assertThat(counter.sold()).isEqualTo(100);
        assertThat(counter.available()).isZero();
    }
}
