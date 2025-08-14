package hazem.ConcuranceAndMultiThreads;

import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedData {
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private int data = 0;

    public void readData() {
        lock.readLock().lock();
        try {
            System.out.println("Read Data: " + data);
        } finally {
            lock.readLock().unlock();
        }
    }

    public void writeData(int value) {
        lock.writeLock().lock();
        try {
            data = value;
            System.out.println("Wrote Data: " + value);
        } finally {
            lock.writeLock().unlock();
        }
    }
}

public class ReadWriteLockExample {
    public static void main(String[] args) {
        SharedData shared = new SharedData();

        Thread reader1 = new Thread(shared::readData);
        Thread writer = new Thread(() -> shared.writeData(42));
        Thread reader2 = new Thread(shared::readData);

        reader1.start();
        writer.start();
        reader2.start();
    }
}

