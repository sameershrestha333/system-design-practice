package lld.designpattern.behavioral.state.withstate.demo;

import lld.designpattern.behavioral.state.withstate.CastlesPayment;
import lld.designpattern.behavioral.state.withstate.CheckoutService;
import lld.designpattern.behavioral.state.withstate.LockedState;

// State interview example. Delegate checkout actions to the current locked or unlocked state.
public class CheckoutServiceDemo {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService(new CastlesPayment());

        checkoutService.addProduct();
        checkoutService.makePayment();
        checkoutService.setCurrentState(new LockedState());

        checkoutService.makePayment();
    }
}
