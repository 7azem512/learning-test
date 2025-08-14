package hazem.ConcuranceAndMultiThreads;

public class PauseThreadExample {
    public static void main(String[] args) {
        System.out.println("Thread starts: " + Thread.currentThread().getName());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println("Thread was interrupted!");
        }

        System.out.println("Thread resumes: " + Thread.currentThread().getName());
    }
}

