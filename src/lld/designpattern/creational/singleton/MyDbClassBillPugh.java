package lld.designpattern.creational.singleton;

// Singleton — provides one shared instance
// Preferred interview example: Java initializes the static holder lazily and safely across threads.
public class MyDbClassBillPugh {

    private MyDbClassBillPugh() {
        System.out.println("Object Created");
    }

    // Initialization holder — lazily initializes the shared instance
    private static class Holder {
        private static final MyDbClassBillPugh INSTANCE = new MyDbClassBillPugh();
    }

    public static MyDbClassBillPugh getInstance() {
        return Holder.INSTANCE;

    }


}
