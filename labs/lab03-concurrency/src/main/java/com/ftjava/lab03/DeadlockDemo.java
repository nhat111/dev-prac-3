package com.ftjava.lab03;

/** Run: mvn -q -pl labs/lab03-concurrency exec:java ... or just run main() in the IDE, then `jcmd <pid> Thread.print`. */
public class DeadlockDemo {
    public static void main(String[] args) throws InterruptedException {
        var bank = new BankService();
        var a = new BankService.Account(1, 1_000);
        var b = new BankService.Account(2, 1_000);
        Thread t1 = new Thread(() -> bank.transfer(a, b, 10), "transfer-A-to-B");
        Thread t2 = new Thread(() -> bank.transfer(b, a, 10), "transfer-B-to-A");
        t1.start(); t2.start();
        t1.join(3000); t2.join(3000);
        System.out.println(t1.isAlive() || t2.isAlive() ? "DEADLOCK? threads still alive — take a thread dump now" : "finished");
        System.out.println("PID = " + ProcessHandle.current().pid());
        Thread.sleep(60_000);
    }
}
