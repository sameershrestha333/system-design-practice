package lld.designpattern.behavioral.state.withoutstate.demo;

import lld.designpattern.behavioral.state.withoutstate.CastlesPayment;
import lld.designpattern.behavioral.state.withoutstate.CheckoutService;

public class PaymentServiceDemo {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService(new CastlesPayment());
        checkoutService.addProduct();
        checkoutService.makePayment();


    }
}
