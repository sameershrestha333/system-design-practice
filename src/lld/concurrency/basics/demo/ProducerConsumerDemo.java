package lld.concurrency.basics.demo;

import lld.concurrency.basics.OrderBuffer;

public class ProducerConsumerDemo {
    public static void main(String[] args) throws InterruptedException {
        OrderBuffer buffer = new OrderBuffer();
        int totalOrders = 6;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= totalOrders; i++) {
                    buffer.put(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= totalOrders; i++) {
                    buffer.take();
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
