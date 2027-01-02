package lld.oop.pillars.encapsulation;

import java.util.ArrayList;
import java.util.List;

public class SalesHistory {

    private final List<String> transactions = new ArrayList<>();

    public List<String> getTransactions() {
        return List.copyOf(transactions);
    }

    public void addTransaction(String txn) {
        this.transactions.add(txn);
    }
}
