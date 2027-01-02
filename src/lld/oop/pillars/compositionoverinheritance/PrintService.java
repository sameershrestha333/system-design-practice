package lld.oop.pillars.compositionoverinheritance;

public enum PrintService {
    PAPER, DIGITAL;

    public void printReceipt() {
        if (this == DIGITAL) {
            System.out.println("Printing receipt Digitally....");
        } else {
            System.out.println("Printing receipt....");
        }
    }
}
