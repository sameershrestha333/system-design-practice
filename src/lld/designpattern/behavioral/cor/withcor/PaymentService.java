package lld.designpattern.behavioral.cor.withcor;

public class PaymentService {
    private final PaymentHandler paymentHandlerChain;

    public PaymentService() {
        paymentHandlerChain = new SaleStatusHandler();

        paymentHandlerChain.setNext(new PaymentLockHandler())
                .setNext(new OfflineEligibilityHandler());
    }

    public void pay(PaymentRequest paymentRequest) {

        if (!paymentHandlerChain.handle(paymentRequest)) {
            return;
        }
        System.out.println("Validation pass and now payment started");

    }
}
