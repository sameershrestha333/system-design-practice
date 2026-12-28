package lld.concurrency.basics;

public class SynchronizedCounter {
    private int count = 0;

    public int getCount() {
        return count;
    }

    // Only one thread can increment this counter at a time.
    public void increment() {
        synchronized (this) {
            count++;
        }
    }
}
