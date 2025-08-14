package hazem.ConcuranceAndMultiThreads;

import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
private final ReentrantLock lock = new ReentrantLock();
private int count = 0;
public void increment() {
    lock.lock();
    try {
        count++;
        System.out.println("count: " + count );
    } finally {
        lock.unlock();
    }
}
}
public class ReentrantLockExample {
    public static void main(String[] args) {
        SharedResource resource=new SharedResource();
        Thread t1=new Thread(resource::increment);
        Thread t2=new Thread(resource::increment);


        t1.start();
        t2.start();
    }
}
