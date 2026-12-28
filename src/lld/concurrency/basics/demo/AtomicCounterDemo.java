package lld.concurrency.basics.demo;

import lld.concurrency.basics.AtomicCounter;

public class AtomicCounterDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicCounter counter = new AtomicCounter();
        int incrementLimit = 10_000;

        Runnable task = () -> {
            for (int i = 0; i < incrementLimit; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        // Start both workers before waiting so their increments can overlap.
        t1.start();
        t2.start();

        // Wait for both workers before reading the final count.
        t1.join();
        t2.join();

        System.out.println("Expected: " + incrementLimit * 2);
        System.out.println("Actual: " + counter.getCount());
    }
}
