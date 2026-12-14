package com.ftjava.lab02;

import java.util.ArrayList;
import java.util.List;

/**
 * TASK 5 — Observer: placing an order directly calls inventory, email, loyalty.
 * Adding "analytics" means editing OrderEvents. Decouple publishers from subscribers.
 */
public class OrderEvents {
    public final List<String> log = new ArrayList<>();

    public void orderPlaced(String orderId, String customerEmail, long amount) {
        log.add("inventory reserved for " + orderId);
        log.add("email sent to " + customerEmail);
        log.add("loyalty points +" + (amount / 1000) + " for " + customerEmail);
    }
}
