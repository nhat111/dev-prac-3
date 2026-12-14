package com.ftjava.lab03;

/** TASK 1 — Race condition: 100 seats, 1000 concurrent buyers → oversold. Fix it (compare ≥2 approaches). */
public class TicketCounter {
    private int available;
    private int sold;

    public TicketCounter(int seats) { this.available = seats; }

    public boolean buy() {
        if (available > 0) {          // check
            simulateWork();
            available--;              // then act
            sold++;
            return true;
        }
        return false;
    }

    public int sold() { return sold; }
    public int available() { return available; }

    private static void simulateWork() { Thread.onSpinWait(); }
}
