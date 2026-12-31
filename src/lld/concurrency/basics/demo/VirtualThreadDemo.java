package lld.concurrency.basics.demo;

public class VirtualThreadDemo {

    private static void checkOrder(int orderId) {
        System.out.println("Checking order " + orderId
                + " | Virtual: " + Thread.currentThread().isVirtual());

        try {
            // Simulate waiting for the order status API.
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Order " + orderId + " is ready");
    }

    public static void main(String[] args) throws InterruptedException {
        Thread first = Thread.startVirtualThread(() -> checkOrder(101));
        Thread second = Thread.startVirtualThread(() -> checkOrder(102));

        first.join();
        second.join();

        System.out.println("Both checks finished");
    }
}
