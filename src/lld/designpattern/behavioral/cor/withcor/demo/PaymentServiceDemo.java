package lld.designpattern.behavioral.cor.withcor.demo;

import lld.designpattern.behavioral.cor.withcor.PaymentRequest;
import lld.designpattern.behavioral.cor.withcor.PaymentService;

// Chain of Responsibility interview example. Pass a payment through ordered checks and stop when a check rejects it.
public class PaymentServiceDemo {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        PaymentRequest paymentRequest = new PaymentRequest();

        paymentRequest.setPaymentLocked(true);

        paymentService.pay(paymentRequest);
    }
}
