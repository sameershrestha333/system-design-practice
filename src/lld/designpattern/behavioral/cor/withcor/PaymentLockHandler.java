package lld.designpattern.behavioral.cor.withcor;

public class PaymentLockHandler extends PaymentHandler {
    @Override
    protected boolean validate(PaymentRequest paymentRequest) {
        if (paymentRequest.isPaymentLocked()) {
            System.out.println("isPaymentLocked : " + paymentRequest.isPaymentLocked());
            return false;
        }
        return true;
    }
}
