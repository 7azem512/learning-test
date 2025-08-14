package hazem.ConcuranceAndMultiThreads;
/**
 * Represents a shared resource used to demonstrate thread synchronization.
 * This class provides methods for incrementing a counter with both synchronized methods
 * and synchronized blocks.
 *
 * The counter is accessed and modified by multiple threads,
 * requiring synchronization to prevent race conditions and to ensure thread safety.
 */
class sharedResource3 {
    private int count = 0;
    public synchronized void increment2() {
        count++;
        System.out.println("count: " + count );
    }

    public void increment() {
        synchronized (this) {
            count++;
            System.out.println("Count: " + count);
        }
    }
}
public class SynchronizedMethodExample {
    public static void main(String[] args) {
        sharedResource3 resource=new sharedResource3();
        Thread t1=new Thread(resource::increment2);
        Thread t2=new Thread(resource::increment2);
        t1.start();
        t2.start();
    }
}
