package lld.designpattern.creational.factorymethod.demo;

import lld.designpattern.creational.factorymethod.AdyenProcessorFactory;
import lld.designpattern.creational.factorymethod.CastlesProcessorFactory;
import lld.designpattern.creational.factorymethod.PaymentProcessorFactory;


// Factory Method interview example. Let each provider factory create its own payment processor.
public class PaymentServiceDemo {

    public static void main(String[] args) {
        PaymentProcessorFactory castlesProcessorFactory = new CastlesProcessorFactory();
        castlesProcessorFactory.createPaymentProcessor().pay();

        PaymentProcessorFactory adyenProcessorFactory = new AdyenProcessorFactory();
        adyenProcessorFactory.createPaymentProcessor().pay();
    }
}
