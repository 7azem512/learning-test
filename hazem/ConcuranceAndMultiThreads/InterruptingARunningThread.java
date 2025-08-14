package hazem.ConcuranceAndMultiThreads;

class myRunable implements Runnable{

    /**
     * Executes the logic for a thread in a loop until it is interrupted.
     * Within the loop, the thread prints a message indicating it is running and sleeps
     * for a specified duration. If an {@code InterruptedException} occurs during sleep,
     * the thread catches the exception, prints a message indicating it is sleeping,
     * and re-interrupts itself to handle proper thread interruption behavior.
     *
     * After the loop exits due to an interruption signal, the thread prints a
     * message indicating that it has been interrupted.
     */
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()){
            System.out.println("Thread is running...");
            try {
                Thread.sleep(3000);

            }
            catch (InterruptedException e){
                System.out.println("Thread is sleeping...");
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Thread is interrupted...");
    }
}
public class InterruptingARunningThread {
    public static void main(String[] args) {
        Thread thread = new Thread(new myRunable());
        thread.start();

        try {
            Thread.sleep(3000); // Main thread sleeps for 3 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        thread.interrupt(); // Interrupt the thread
    }
}
