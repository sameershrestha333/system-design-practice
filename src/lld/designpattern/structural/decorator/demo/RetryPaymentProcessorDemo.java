package lld.designpattern.structural.decorator.demo;

import lld.designpattern.creational.factory.withoutfactory.AdyenProcessor;
import lld.designpattern.creational.factory.withoutfactory.PaymentProcessor;
import lld.designpattern.structural.decorator.RetryDecoratorPaymentProcessor;

// Decorator interview example. Wrap a payment processor to add retry behavior.
public class RetryPaymentProcessorDemo {
    public static void main(String[] args) {

        PaymentProcessor paymentProcessor = new RetryDecoratorPaymentProcessor(new AdyenProcessor(), 3);
        //RetryDecoratorPaymentProcessor retryAdyenPaymentProcessor = new RetryDecoratorPaymentProcessor(new AdyenProcessor(), 3);

        paymentProcessor.pay();
    }
}
