package lld.designpattern.behavioral.cor.withoutcor.demo;

import lld.designpattern.behavioral.cor.withoutcor.PaymentRequest;
import lld.designpattern.behavioral.cor.withoutcor.PaymentService;

public class PaymentServiceDemo {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        PaymentRequest paymentRequest = new PaymentRequest();

        paymentRequest.setPaymentLocked(true);
        
        paymentService.pay(paymentRequest);
    }
}
