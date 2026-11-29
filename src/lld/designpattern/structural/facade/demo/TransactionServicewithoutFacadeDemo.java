package lld.designpattern.structural.facade.demo;

import lld.designpattern.structural.facade.PaymentService;
import lld.designpattern.structural.facade.ReceiptService;
import lld.designpattern.structural.facade.SalesService;

public class TransactionServicewithoutFacadeDemo {
    public static void main(String[] args) {
        String transId = "txn122";

        new PaymentService().pay(transId);
        new SalesService().saveAndClose(transId);
        new ReceiptService().printReceipt(transId);
    }
}
