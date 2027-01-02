package lld.oop.pillars.compositionoverinheritance;

public class CheckoutService {
    private final PaymentProcessor paymentProcessor;
    private final PrintService printService;

    public CheckoutService(PaymentProcessor paymentProcessor, PrintService printService) {
        this.paymentProcessor = paymentProcessor;
        this.printService = printService;
    }

    public void checkout(int amount) {
        paymentProcessor.pay(amount);
        printService.printReceipt();
    }
}
