package lld.oop.pillars.compositionoverinheritance;

public class PaymentProcessorDemo {
    public static void main(String[] args) {

        CheckoutService adyenCheckout = new CheckoutService(new AdyenPayment());
        adyenCheckout.checkout(10);

        System.out.println("*********************");

        CheckoutService paxCheckout = new CheckoutService(new PaxPayment());
        paxCheckout.checkout(5);

    }
}
