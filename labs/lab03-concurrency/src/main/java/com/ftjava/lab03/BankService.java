package com.ftjava.lab03;

/**
 * TASK 2 — Deadlock: transfer(A,B) and transfer(B,A) concurrently can hang forever.
 * 1) Reproduce with DeadlockDemo, capture a thread dump (jstack/jcmd) → save as deadlock-dump.txt
 * 2) Fix with lock ordering. 3) Alternative fix with ReentrantLock.tryLock(timeout). Compare.
 */
public class BankService {

    public static class Account {
        final long id;
        long balance;
        public Account(long id, long balance) { this.id = id; this.balance = balance; }
        public long balance() { return balance; }
    }

    public void transfer(Account from, Account to, long amount) {
        synchronized (from) {
            sleep(10);
            synchronized (to) {
                if (from.balance < amount) throw new IllegalStateException("Insufficient funds");
                from.balance -= amount;
                to.balance += amount;
            }
        }
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
