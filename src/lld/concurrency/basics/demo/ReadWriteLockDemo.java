package lld.concurrency.basics.demo;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockDemo {

    private static final ReadWriteLock lock = new ReentrantReadWriteLock();
    private static int price = 10;

    // Multiple customers can read the price at the same time.
    private static void readPrice() {
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " reads $" + price);
        } finally {
            lock.readLock().unlock();
        }
    }

    // The admin needs exclusive access to update the price.
    private static void updatePrice(int newPrice) {
        lock.writeLock().lock();
        try {
            price = newPrice;
            System.out.println("Admin updated price to $" + price);
        } finally {
            lock.writeLock().unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread customer1 = new Thread(() -> readPrice(), "Customer 1");
        Thread customer2 = new Thread(() -> readPrice(), "Customer 2");
        Thread admin = new Thread(() -> updatePrice(15), "Admin");

        customer1.start();
        customer2.start();
        admin.start();

        customer1.join();
        customer2.join();
        admin.join();

        readPrice();
    }
}
