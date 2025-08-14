package hazem.ConcuranceAndMultiThreads;

class MyThread extends Thread{
    @Override
    public void run(){
        System.out.println("Thread is runing "+Thread.currentThread().getName());


    }
}
public class StartMyFristThread {
    public static void main(String[] args) {
        MyThread t1=new MyThread();
        t1.start();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        MyThread t2=new MyThread();
        t2.start();
    }

}
