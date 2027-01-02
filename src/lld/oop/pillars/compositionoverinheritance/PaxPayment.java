package lld.oop.pillars.compositionoverinheritance;

public class PaxPayment implements PaymentProcessor {
    @Override
    public void pay(int amount) {
        System.out.println("paying done with Pax... with amount " + amount);
        printReceiptDigital();
    }

    private void printReceiptDigital() {
        System.out.println("Printing receipt Digitally....");
    }
}
