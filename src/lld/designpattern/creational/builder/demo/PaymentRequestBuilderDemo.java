package lld.designpattern.creational.builder.demo;

import lld.designpattern.creational.builder.PaymentRequest;

import java.math.BigDecimal;

// Builder interview example. Chain fields, validate in build(), and use toBuilder() to copy a request with a changed currency.
public class PaymentRequestBuilderDemo {
    public static void main(String[] args) {
        PaymentRequest paymentRequest = new PaymentRequest.Builder()
                .setAmount(new BigDecimal(10))
                .setCurrency("USD")
                .setTransId("3455").build();

        // modify something and if we want to update the currency
        PaymentRequest updatedPaymentRequest = paymentRequest.toBuilder().setCurrency("AUD").build();
        System.out.println(updatedPaymentRequest.toString());
    }
}
