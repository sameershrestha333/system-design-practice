package lld.concurrency.basics.demo;

public class ThreadSleepDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread emailThread = new Thread(
                () -> {
                    System.out.println("Sending email...");

                    // Only the email thread pauses. The main thread can continue.
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException exception) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    System.out.println("Email sent successfully");

                }
        );

        emailThread.start();
        System.out.println("Main thread finished");
    }
}
