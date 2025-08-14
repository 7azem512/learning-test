package hazem.dataStucture;

public class MyQueue {
    private int arr[];
    private int front,rear,size,capacity;

    public MyQueue( int size) {
        arr=new int[size];
        capacity = size;
        rear = -1;
        front = 0;
        size=0;
    }
    public boolean IsFull(){
        return size==capacity;
    }
    public boolean IsEmpty(){
        return size==0;
    }
    public void Enqueue(int NewValue){
        if(IsFull()){
            System.out.println("Queue is full");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear]=NewValue;
        size++;
    }
    public int Dequeue(){
        if (IsEmpty()){
            System.out.println("queue is empty !");
            return -1;
        }
        int RemovedElement=arr[front];
        System.out.println("Element " + RemovedElement + " is removed from the queue.");
        front = (front + 1) % capacity;
        size--;
        return RemovedElement;
    }
    public int peek(){
        if (IsEmpty()){
            System.out.println("queue is empty !");
            return -1;
        }
        return arr[front];
    }

    public static void main(String[] args) {
        MyQueue q=new MyQueue(5);
        q.Enqueue(10);
        q.Enqueue(20);
        q.Enqueue(30);

        System.out.println("Front element is: " + q.peek());
        q.Dequeue();
        System.out.println("Front element is: " + q.peek());
        System.out.println("Is queue empty? " + q.IsEmpty());
    }


}
