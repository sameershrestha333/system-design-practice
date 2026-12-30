package lld.concurrency.basics.demo;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchDemo {

    public static void main(String[] args) throws InterruptedException {
        CountDownLatch ready = new CountDownLatch(2);

        Thread cook = new Thread(() -> {
            System.out.println("Sandwich ready");
            ready.countDown();
        });

        Thread barista = new Thread(() -> {
            System.out.println("Coffee ready");
            ready.countDown();
        });

        cook.start();
        barista.start();

        // Wait until both items are ready.
        ready.await();
        System.out.println("Order ready for pickup");
    }
}
