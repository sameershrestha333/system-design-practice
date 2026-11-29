package lld.designpattern.creational.abstractfactory.demo;

import lld.designpattern.creational.abstractfactory.AbstractPaymentProviderFactory;
import lld.designpattern.creational.abstractfactory.AdyenProviderFactory;
import lld.designpattern.creational.abstractfactory.CastlesProviderFactory;


// Abstract Factory interview example. Create matching payment and refund processors through one provider factory.
public class PaymentServiceDemo {

    public static void main(String[] args) {
        AbstractPaymentProviderFactory processorFactory = new CastlesProviderFactory();
        processorFactory.createPaymentProcessor().pay();

        processorFactory.createRefundProcessor().refund();


        AbstractPaymentProviderFactory adyenProcessorFactory = new AdyenProviderFactory();
        adyenProcessorFactory.createPaymentProcessor().pay();
        adyenProcessorFactory.createRefundProcessor().refund();

    }
}
