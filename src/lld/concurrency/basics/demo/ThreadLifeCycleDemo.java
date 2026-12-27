package lld.concurrency.basics.demo;

public class ThreadLifeCycleDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            System.out.println("Running: " + Thread.currentThread().getState());

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        System.out.println("Before start: " + t1.getState());

        t1.start();
        System.out.println("After start: " + t1.getState());

        // The worker may be sleeping here. Its exact state depends on scheduling.
        Thread.sleep(500);
        System.out.println("After 500 ms: " + t1.getState());

        // main waits for t1 to finish before checking its final state.
        t1.join();
        System.out.println("After join: " + t1.getState());
    }
}
