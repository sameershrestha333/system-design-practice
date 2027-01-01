package lld.oop.pillars;

public class AdyenProcessor extends PaymentProcessor {
    @Override
    public void pay(int amount) {
        System.out.println("Payment with Adyen with amount : " + amount);
        markPaid();
    }
}
