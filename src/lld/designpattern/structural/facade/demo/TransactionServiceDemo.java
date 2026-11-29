package lld.designpattern.structural.facade.demo;

import lld.designpattern.structural.facade.PaymentService;
import lld.designpattern.structural.facade.ReceiptService;
import lld.designpattern.structural.facade.SalesService;
import lld.designpattern.structural.facade.TransactionServiceFacade;

// Facade interview example. Coordinate payment, sales, and receipt services through one checkout call.
public class TransactionServiceDemo {
    public static void main(String[] args) {
        String transId = "txn122";

        TransactionServiceFacade transactionService = new TransactionServiceFacade(new PaymentService(), new
                SalesService(), new ReceiptService());

        transactionService.checkout(transId);
    }
}
