package lld.designpattern.behavioral.cor.withcor;

public class SaleStatusHandler extends PaymentHandler{
    @Override
    protected boolean validate(PaymentRequest paymentRequest) {
        if (SaleStatus.OPEN != paymentRequest.getSaleStatus()) {
            System.out.println("SaleStatus : " + paymentRequest.getSaleStatus());
            return false;
        }
        return true;
    }
}
