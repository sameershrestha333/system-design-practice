package lld.designpattern.behavioral.cor.withoutcor;

public class PaymentService {

    public void pay(PaymentRequest paymentRequest) {

        String validationMessage = "Validation failed ";
        if (SaleStatus.OPEN != paymentRequest.getSaleStatus()) {
            System.out.println(validationMessage + ", SaleStatus : " + paymentRequest.getSaleStatus());
            return;
        }

        if (paymentRequest.isPaymentLocked()) {
            System.out.println(validationMessage + ",  isPaymentLocked : " + paymentRequest.isPaymentLocked());
            return;
        }

        if (paymentRequest.isKioskOffline() && !paymentRequest.isOfflineEligible()) {
            System.out.println(validationMessage + ",  isOfflineEligible : " + paymentRequest.isOfflineEligible());
            return;
        }

        System.out.println("Validation pass and now payment started");

    }
}
