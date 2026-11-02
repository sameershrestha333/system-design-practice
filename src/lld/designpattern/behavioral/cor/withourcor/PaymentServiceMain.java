package lld.designpattern.behavioral.cor.withourcor;

public class PaymentServiceMain {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        PaymentRequest paymentRequest = new PaymentRequest();

        paymentRequest.setPaymentLocked(true);
        
        paymentService.pay(paymentRequest);
    }
}
