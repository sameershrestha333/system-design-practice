package lld.concurrency.basics.demo;

import lld.concurrency.basics.SynchronizedCounter;

public class SynchronizedRaceConditionDemo {
    public static void main(String[] args) throws InterruptedException {
        SynchronizedCounter counter = new SynchronizedCounter();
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

        t1.join();
        t2.join();

        System.out.println("Expected: " + incrementLimit * 2);
        System.out.println("Actual: " + counter.getCount());
    }
}
