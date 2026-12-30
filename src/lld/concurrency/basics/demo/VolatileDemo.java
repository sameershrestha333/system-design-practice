package lld.concurrency.basics.demo;

public class VolatileDemo {

    // The cook sees the manager's update when it next reads this flag.
    private static volatile boolean kitchenOpen = true;

    public static void main(String[] args) throws InterruptedException {
        Thread cook = new Thread(() -> {
            while (kitchenOpen) {
                Thread.onSpinWait();
            }

            System.out.println("Cook stopped");
        });

        cook.start();
        Thread.sleep(100);

        System.out.println("Manager closes the kitchen");
        kitchenOpen = false;

        cook.join();
        System.out.println("Shift ended");
    }
}
