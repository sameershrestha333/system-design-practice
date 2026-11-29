package lld.designpattern.creational.factory.withoutfactory.demo;

import lld.designpattern.creational.factory.withoutfactory.FundingPaymentService;
import lld.designpattern.creational.factory.withoutfactory.PurchasePaymentService;

// Client — assembles and uses the pattern
public class PaymentServiceDemo {

    public static void main(String[] args) {
        PurchasePaymentService paymentService = new PurchasePaymentService();
        paymentService.pay("CASTLES");

        FundingPaymentService fundingPaymentService = new FundingPaymentService();
        fundingPaymentService.pay("CASTLES");
    }
}
