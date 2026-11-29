package lld.designpattern.creational.factory.withfactory.demo;

import lld.designpattern.creational.factory.withfactory.FundingPaymentService;
import lld.designpattern.creational.factory.withfactory.PurchasePaymentService;


// Simple Factory interview example. Use a registry to select a payment processor for the requested provider.
public class PaymentServiceDemo {

    public static void main(String[] args) {
        PurchasePaymentService paymentService = new PurchasePaymentService();
        paymentService.pay("CASTLES");

        FundingPaymentService fundingPaymentService = new FundingPaymentService();
        fundingPaymentService.pay("CASTLES");
    }
}
