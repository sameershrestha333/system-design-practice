package lld.oop.pillars;

public abstract class PaymentProcessor {
    private boolean paid;

    protected void markPaid() {
        System.out.println("Marked as paid");
        paid = true;
    }

    public boolean isPaid() {
        return paid;
    }

    public abstract void pay(int amount);

    public void printReceipt() {
        if (paid) {
            System.out.println("Printing receipt");
        }
    }
}
