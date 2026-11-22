package lld.designpattern.creational.builder;

import java.math.BigDecimal;

// Product — object created by the Builder
public record PaymentRequestRecord(
        String transId,
        BigDecimal amount,
        String currency,
        boolean allowOfflineTxn,
        boolean isEbt) {

    // Validate both direct construction and requests created through the builder.
    public PaymentRequestRecord {
        if (transId == null || transId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID is required.");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Currency is required.");
        }

    }

    public Builder toBuilder() {
        return new Builder()
                .setTransId(transId)
                .setAmount(amount)
                .setCurrency(currency)
                .setAllowOfflineTxn(allowOfflineTxn)
                .setEbt(isEbt);
    }

    // The builder collects values and passes them to the record constructor.
    public static class Builder {
        private String transId;
        private BigDecimal amount;
        private String currency;
        private boolean allowOfflineTxn;
        private boolean isEbt;

        // setter-like methods that return the Builder, so calls can be chained. Getters aren’t required
        public Builder setTransId(String transId) {
            this.transId = transId;
            return this;
        }

        public Builder setAmount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public Builder setCurrency(String currency) {
            this.currency = currency;
            return this;
        }

        public Builder setAllowOfflineTxn(boolean allowOfflineTxn) {
            this.allowOfflineTxn = allowOfflineTxn;
            return this;
        }

        public Builder setEbt(boolean ebt) {
            isEbt = ebt;
            return this;
        }

        public PaymentRequestRecord build() {
            return new PaymentRequestRecord(transId, amount, currency, allowOfflineTxn, isEbt);
        }
    }

}


