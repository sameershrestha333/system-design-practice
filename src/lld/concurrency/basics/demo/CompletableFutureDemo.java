package lld.concurrency.basics.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CompletableFutureDemo {
    public static void main(String[] args) {
        int totalOrders = 6;
        List<CompletableFuture<Void>> futures = new ArrayList<>();

        // Reuse two kitchen workers for all six orders.
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            for (int i = 1; i <= totalOrders; i++) {
                int order = i;

                CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
                    String worker = Thread.currentThread().getName();
                    System.out.println(worker + " started order " + order);

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new CompletionException(e);
                    }

                    // Simulate a failure for one order.
                    if (order == 2) {
                        throw new IllegalStateException("Oven unavailable");
                    }

                    return "Order " + order;
                }, executor)
                        .thenApply(result -> result + " is ready")
                        .exceptionally(error -> "Order " + order + " failed. Please reorder.")
                        .thenAccept(message -> System.out.println("Customer notified: " + message));

                futures.add(future);
            }

            // Wait for every notification before closing the kitchen.
            for (CompletableFuture<Void> future : futures) {
                future.join();
            }
        }
        System.out.println("Kitchen closed");
    }
}
