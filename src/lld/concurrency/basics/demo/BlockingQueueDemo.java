package lld.concurrency.basics.demo;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueDemo {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);
        int totalOrders = 6;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= totalOrders; i++) {
                    queue.put(i);
                    System.out.println("Produced : " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= totalOrders; i++) {
                    int order = queue.take();
                    System.out.println("Consumed : " + order);

                    // Prepare each order after releasing the buffer lock.
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("All orders completed");
    }
}
