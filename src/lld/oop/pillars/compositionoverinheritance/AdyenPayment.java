package lld.oop.pillars.compositionoverinheritance;

public class AdyenPayment implements PaymentProcessor {
    @Override
    public void pay(int amount) {
        System.out.println("paying done with Adyen... with amount " + amount);
    }
}
