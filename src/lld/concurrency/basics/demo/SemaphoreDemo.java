package lld.concurrency.basics.demo;

import lld.concurrency.basics.ParkingArea;

public class SemaphoreDemo {

    public static void main(String[] args)
            throws InterruptedException {

        ParkingArea area = new ParkingArea();

        Runnable task = () -> {
            try {
                area.park();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread t1 = new Thread(task, "Car 1");
        Thread t2 = new Thread(task, "Car 2");
        Thread t3 = new Thread(task, "Car 3");

        // Start all three cars.
        t1.start();
        t2.start();
        t3.start();

        // Wait for all cars to finish.
        t1.join();
        t2.join();
        t3.join();

        System.out.println("All cars finished");
    }
}