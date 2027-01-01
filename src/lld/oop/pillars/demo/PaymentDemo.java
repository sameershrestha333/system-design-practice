package lld.oop.pillars.demo;

import lld.oop.pillars.AdyenProcessor;
import lld.oop.pillars.PaxProcessor;
import lld.oop.pillars.PaymentProcessor;

public class PaymentDemo {
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new AdyenProcessor();

        paymentProcessor.pay(10);
        System.out.println("Paid : " + paymentProcessor.isPaid());
        paymentProcessor.printReceipt();

        System.out.println("***************************");
        paymentProcessor = new PaxProcessor();
        paymentProcessor.pay(20);

        System.out.println("Paid : " + paymentProcessor.isPaid());
        paymentProcessor.printReceipt();
    }
}
