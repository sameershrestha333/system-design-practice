package lld.designpattern.behavioral.strategy.demo;

import lld.designpattern.behavioral.strategy.CastlesPayment;
import lld.designpattern.behavioral.strategy.PaymentService;

// Strategy interview example. Pass a provider strategy to the payment service to choose how it processes a payment.
public class PaymentServiceDemo {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService(new CastlesPayment());

        paymentService.pay();


    }
}
