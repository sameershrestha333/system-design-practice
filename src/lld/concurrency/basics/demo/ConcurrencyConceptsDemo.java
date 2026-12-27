package lld.concurrency.basics.demo;

import lld.concurrency.basics.MyTask;
import lld.concurrency.basics.MyThread;

public class ConcurrencyConceptsDemo {
    public static void main(String[] args) {
        System.out.println("Main thread: "
                + Thread.currentThread().getName());

        // 1. Extending Thread
        MyThread t1 = new MyThread();
        t1.start();


        // 2. Implementing Runnable — reuse the same task
        MyTask task = new MyTask();

        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t2.start();
        t3.start();

        // 3. Using Lambda
        Thread lambdaThread = new Thread(() -> {
            System.out.println("Lambda task running on "
                    + Thread.currentThread().getName());
        });

        lambdaThread.start();
    }
}
