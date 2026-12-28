package lld.concurrency.basics.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableThreadPoolDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        int totalOrders = 6;
        List<Future<String>> futures = new ArrayList<>();

        // Reuse two kitchen workers for all six orders.
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {

            for (int i = 1; i <= totalOrders; i++) {
                int order = i;
                Callable<String> task = () -> {
                    String worker = Thread.currentThread().getName();
                    System.out.println(worker + " started order " + order);

                    Thread.sleep(1000);

                    return worker + " finished order " + order;
                };
                Future<String> future = executor.submit(task);
                futures.add(future);
            }

            // Collect results after submitting all orders.

            for (Future<String> future : futures)
                System.out.println(future.get());
        }
        System.out.println("Kitchen closed");
    }
}
