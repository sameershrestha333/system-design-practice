package lld.designpattern.creational.builder.demo;

import lld.designpattern.creational.builder.ConstructorPaymentRequest;

import java.math.BigDecimal;

public class ConstructorPaymentRequestDemo {
    public static void main(String[] args) {
        ConstructorPaymentRequest paymentRequest = new ConstructorPaymentRequest("122", new BigDecimal(10), "USD", false, false);

        System.out.println(paymentRequest.toString());
    }
}
