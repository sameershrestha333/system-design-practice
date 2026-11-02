package lld.designpattern.behavioral.cor.withcor;

public class OfflineEligibilityHandler extends PaymentHandler {
    @Override
    protected boolean validate(PaymentRequest paymentRequest) {
        if (paymentRequest.isKioskOffline() && !paymentRequest.isOfflineEligible()) {
            System.out.println("isOfflineEligible : " + paymentRequest.isOfflineEligible());
            return false;
        }
        return true;
    }
}
