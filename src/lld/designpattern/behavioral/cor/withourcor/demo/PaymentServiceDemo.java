package lld.designpattern.behavioral.cor.withourcor.demo;

import lld.designpattern.behavioral.cor.withourcor.PaymentRequest;
import lld.designpattern.behavioral.cor.withourcor.PaymentService;

public class PaymentServiceDemo {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        PaymentRequest paymentRequest = new PaymentRequest();

        paymentRequest.setPaymentLocked(true);
        
        paymentService.pay(paymentRequest);
    }
}
