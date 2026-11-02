package lld.designpattern.behavioral.cor.withcor;

public abstract class PaymentHandler {
    protected PaymentHandler next;


    public PaymentHandler setNext(PaymentHandler next) {
        this.next = next;
        return next;
    }

    public final boolean handle(PaymentRequest paymentRequest) {
        System.out.println("Running : " + getClass().getSimpleName());
        if (!validate(paymentRequest)) {
            return false;
        }
        return next == null || next.handle(paymentRequest);

    }

    protected abstract boolean validate(PaymentRequest paymentRequest);
}
