package lld.concurrency.basics.demo;

public class DeadlockPreventionDemo {
    public static void main(String[] args) {
        Object oven = new Object();
        Object mixer = new Object();

        Runnable prepareOrder = (
                () -> {
                    String cook = Thread.currentThread().getName();

                    synchronized (oven) {
                        System.out.println(cook + " Acquired Oven");

                        synchronized (mixer) {
                            System.out.println(cook + " Acquired mixer");

                            System.out.println(cook + "prepare the order\n");

                        }

                    }


                }
        );

        Thread cook1 = new Thread(prepareOrder, "cook1");
        Thread cook2 = new Thread(prepareOrder, "cook2");

        cook1.start();
        cook2.start();
    }

    private static void sleep() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
