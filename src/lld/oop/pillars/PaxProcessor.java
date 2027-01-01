package lld.oop.pillars;

public class PaxProcessor extends PaymentProcessor {
    @Override
    public void pay(int amount) {
        System.out.println("Payment with Pax with amount : " + amount);
        markPaid();
    }
}
