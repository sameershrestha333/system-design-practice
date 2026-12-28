package lld.concurrency.basics.demo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolDemo {
    public static void main(String[] args) {
        int totalOrders = 6;

        // Reuse two kitchen workers for all six orders.
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {

            for (int i = 1; i <= totalOrders; i++) {
                int order = i;
                // Create a Runnable task for each order.
                Runnable task = () -> {
                    String worker = Thread.currentThread().getName();
                    System.out.println(worker + " started order " + order);

                    try {
                        Thread.sleep(1000);
                        System.out.println(worker + " finished order " + order);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                };
                executor.execute(task);
            }
        }
        System.out.println("Kitchen closed");
    }
}
