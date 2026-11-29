package lld.designpattern.structural.adapter.demo;

import lld.designpattern.structural.adapter.AdyenAdapterPayment;
import lld.designpattern.structural.adapter.AdyenPayment;
import lld.designpattern.structural.adapter.CastlesAdapterPayment;
import lld.designpattern.structural.adapter.CastlesPayment;
import lld.designpattern.structural.adapter.PaymentProcess;
import lld.designpattern.structural.adapter.PaymentRequest;
import lld.designpattern.structural.adapter.SwepayAdapterPayment;
import lld.designpattern.structural.adapter.SwepayPayment;

import java.math.BigDecimal;

// Adapter interview example. Use one payment interface to call providers with different APIs.
public class PaymentServiceDemo {

    public static void main(String[] args) {
        PaymentRequest paymentRequest = new PaymentRequest.Builder().setTransID("dwe").setCurrency("AUD").setAmount(new BigDecimal(10)).build();

        PaymentProcess paymentProcessCastles = new CastlesAdapterPayment(new CastlesPayment());
        paymentProcessCastles.pay(paymentRequest);

        PaymentProcess paymentProcessSwepay = new SwepayAdapterPayment(new SwepayPayment());
        paymentProcessSwepay.pay(paymentRequest);

        PaymentProcess paymentProcessAdyen = new AdyenAdapterPayment(new AdyenPayment());
        paymentProcessAdyen.pay(paymentRequest);

    }
}
