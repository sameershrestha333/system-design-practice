package lld.oop.pillars.encapsulation;

public class SalesHistoryDemo {
    public static void main(String[] args) {
        SalesHistory salesHistory = new SalesHistory();

        // Throws UnsupportedOperationException
        // salesHistory.getTransactions().add("FAKE-TXN");

        salesHistory.addTransaction("Txn_1");
        salesHistory.addTransaction("Txn_2");
        System.out.println(salesHistory.getTransactions());
    }
}
