package lld.designpattern.structural.decoractor.demo;

import lld.designpattern.structural.decoractor.RetryDecoratorPaymentProcessor;

import lld.designpattern.creational.factory.withoutfactory.AdyenProcessor;
import lld.designpattern.creational.factory.withoutfactory.PaymentProcessor;

// Decorator interview example. Wrap a payment processor to add retry behavior.
public class RetryPaymentProcessorDemo {
    public static void main(String[] args) {

        PaymentProcessor paymentProcessor = new RetryDecoratorPaymentProcessor(new AdyenProcessor(), 3);
        //RetryDecoratorPaymentProcessor retryAdyenPaymentProcessor = new RetryDecoratorPaymentProcessor(new AdyenProcessor(), 3);

        paymentProcessor.pay();
    }
}
