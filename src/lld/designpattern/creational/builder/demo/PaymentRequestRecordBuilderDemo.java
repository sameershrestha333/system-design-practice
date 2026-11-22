package lld.designpattern.creational.builder.demo;

import lld.designpattern.creational.builder.PaymentRequestRecord;

import java.math.BigDecimal;

// Builder interview example. Chain fields, validate in the record constructor, and use toBuilder() to copy a request with a changed currency.
public class PaymentRequestRecordBuilderDemo {
    public static void main(String[] args) {
        PaymentRequestRecord paymentRequestRecord = new PaymentRequestRecord.Builder()
                .setAmount(new BigDecimal(10))
                .setCurrency("USD")
                .setTransId("3455").build();

        // modify something and if we want to update the currency
        PaymentRequestRecord updatedPaymentRequest = paymentRequestRecord.toBuilder().setCurrency("AUD").build();
        System.out.println(updatedPaymentRequest.toString());
    }
}
