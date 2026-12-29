package lld.concurrency.basics.demo;

public class DeadlockDemo {
    public static void main(String[] args) {
        Object oven = new Object();
        Object mixer = new Object();

        // Cook1 , acquires first oven then mixer
        Thread cook1 = new Thread(
                () -> {

                    synchronized (oven) {
                        System.out.println("Cook 1 Acquired Oven");
                        sleep();

                        synchronized (mixer) {
                            System.out.println("Cook 1 Acquired mixer");

                        }
                    }


                }
        );

        // Cook2 , acquires first mixer  then oven
        Thread cook2 = new Thread(
                () -> {

                    synchronized (mixer) {
                        System.out.println("Cook 2 Acquired mixer");
                        sleep();

                        synchronized (oven) {
                            System.out.println("Cook 2 Acquired oven");

                        }
                    }


                }
        );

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
