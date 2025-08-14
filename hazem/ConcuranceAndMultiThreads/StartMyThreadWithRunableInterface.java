package hazem.ConcuranceAndMultiThreads;

class MyRunable implements Runnable{

    @Override
    public void run() {
        System.out.println("Runable thread is runing"+ Thread.currentThread().getName());
    }
}
public class StartMyThreadWithRunableInterface {
    public static void main(String[] args) {
        MyRunable runable=new MyRunable();
        Thread t1=new Thread(runable);
        t1.start();
        Thread t2=new Thread(runable);
        t2.start();
        Thread t3=new Thread(()->{

            System.out.println("thread with lambda is running "+Thread.currentThread().getName());
        });
        t3.start();
    }
}
