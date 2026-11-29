package lld.designpattern.behavioral.cor.withoutcor;

public class PaymentRequest {
    private SaleStatus saleStatus = SaleStatus.OPEN;
    private boolean paymentLocked;
    private boolean kioskOffline;
    private boolean offlineEligible;

    public SaleStatus getSaleStatus() {
        return saleStatus;
    }

    public void setSaleStatus(SaleStatus saleStatus) {
        this.saleStatus = saleStatus;
    }

    public boolean isPaymentLocked() {
        return paymentLocked;
    }

    public void setPaymentLocked(boolean paymentLocked) {
        this.paymentLocked = paymentLocked;
    }

    public boolean isKioskOffline() {
        return kioskOffline;
    }

    public void setKioskOffline(boolean kioskOffline) {
        this.kioskOffline = kioskOffline;
    }

    public boolean isOfflineEligible() {
        return offlineEligible;
    }

    public void setOfflineEligible(boolean offlineEligible) {
        this.offlineEligible = offlineEligible;
    }
}
