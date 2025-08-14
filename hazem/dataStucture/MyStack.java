package hazem.dataStucture;

public class MyStack {
    private int[] arr;
    private int capacity;
    private int top;

    public MyStack( int size) {
        arr=new int[size];
        top = -1;
        capacity=size;
    }
    public boolean isFull() {
        return top == capacity - 1;
    }
    public boolean isEmpty() {
        return top == - 1;
    }
    public void push(int newValue){
        if (isFull()){
            System.out.println("stack full");
            return ;
        }
        System.out.println("the newValue is pushed");
        arr[++top]=newValue;

    }
    public int pop(){
        if(isEmpty()){
            System.out.println("stack is empty");
            return -1;
        }
        return arr[top--];
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("stack is empty");
            return -1;
        }
        return arr[top];
    }

    public static void main(String[] args) {
        MyStack stack=new MyStack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element is: " + stack.peek());

        stack.pop();
        System.out.println("Top element after pop: " + stack.peek());

        System.out.println("Is stack empty? " + stack.isEmpty());
    }


}
