package lld.concurrency.basics.demo;

public class ThreadJoinDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread emailThread = new Thread(
                () -> {
                    System.out.println("Email sent successfully");
                }
        );

        Thread smsThread = new Thread(
                () -> {
                    System.out.println("SMS sent successfully");
                }
        );

        // Start both workers before joining so their tasks can overlap.
        emailThread.start();
        smsThread.start();

        emailThread.join();
        smsThread.join();

        System.out.println("All notifications completed");
    }
}
