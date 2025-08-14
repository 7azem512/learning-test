package hazem.ConcuranceAndMultiThreads;
class Runable2 implements Runnable{

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+"is running");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(Thread.currentThread().getName() + " has finished.");


    }
}
public class ExOfJoining {
    public static void main(String[] args)  {
        Runable2 r1=new Runable2();
        Thread t1=new Thread(r1);
        t1.start();
        try {
            t1.join(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        Thread t2=new Thread(r1);
        t2.start();



    }
}
