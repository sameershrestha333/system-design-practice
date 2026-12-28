package lld.concurrency.basics;

import java.util.concurrent.Semaphore;

public class ParkingArea {
    private final Semaphore spots = new Semaphore(2);

    public void park() throws InterruptedException {
        String car = Thread.currentThread().getName();
        System.out.println(car + " arrived");
        spots.acquire();
        try {
            System.out.println(car + " parked");
            Thread.sleep(1000);
        } finally {
            System.out.println(car + " left");
            spots.release();
        }

    }

}
