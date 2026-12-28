package lld.concurrency.basics.demo;

import lld.concurrency.basics.LockCounter;

public class LockCounterDemo {

    public static void main(String[] args)
            throws InterruptedException {

        LockCounter counter = new LockCounter();
        int incrementLimit = 10_000;

        Runnable task = () -> {
            for (int i = 0; i < incrementLimit; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        // Start both workers.
        t1.start();
        t2.start();

        // Wait for both workers to finish.
        t1.join();
        t2.join();

        System.out.println("Expected: " + incrementLimit * 2);
        System.out.println("Actual: " + counter.getCount());
    }
}