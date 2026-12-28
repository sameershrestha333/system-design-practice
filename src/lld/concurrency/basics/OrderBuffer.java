package lld.concurrency.basics;

import java.util.ArrayDeque;
import java.util.Queue;

public class OrderBuffer {

    private final Queue<Integer> orders = new ArrayDeque<>();
    private final int capacity = 2;

    public synchronized void put(int order) throws InterruptedException {

        while (orders.size() == capacity) {
            System.out.println("Buffer full - producer waiting");
            wait();
        }

        orders.add(order);
        System.out.println("Produced: " + order);
        notifyAll();
    }

    public synchronized int take() throws InterruptedException {

        while (orders.isEmpty()) {
            System.out.println("Buffer empty - consumer waiting");
            wait();
        }

        int order = orders.remove();
        System.out.println("Consumed: " + order);
        notifyAll();

        return order;
    }
}
