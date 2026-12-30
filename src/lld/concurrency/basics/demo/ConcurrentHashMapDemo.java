package lld.concurrency.basics.demo;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {

    private static final ConcurrentHashMap<String, String> bookings = new ConcurrentHashMap<>();

    private static void bookSpot(String customer) {
        // A null return means this customer reserved the spot.
        String existingCustomer = bookings.putIfAbsent("A1", customer);

        if (existingCustomer == null) {
            System.out.println(customer + " booked A1");
        } else {
            System.out.println(customer + " could not book A1. Already booked by " + existingCustomer);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread customer1 = new Thread(() -> bookSpot("Customer 1"));
        Thread customer2 = new Thread(() -> bookSpot("Customer 2"));

        customer1.start();
        customer2.start();

        customer1.join();
        customer2.join();

        System.out.println("A1 belongs to " + bookings.get("A1"));
    }
}
