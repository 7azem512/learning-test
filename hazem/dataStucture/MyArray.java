package hazem.dataStucture;

import java.util.Arrays;

public class MyArray {
    private int [] arr;
    private int size;

    //create array with size
    public MyArray(int capacity ){
        arr=new int[capacity];
        size=0;
    }
    //insert new value
    public void insert(int value){
        if (size>=arr.length){
            System.out.println("array is full");
            return;}

        arr[size]=value;
        size++;
    }
    //delete value
    public void delete (int index){
        if (index<0 || index>=size ){
            System.out.println("pad index !");
            return;
        }
        for (int i=0;i<size;i++)
           arr[i]=arr[i+1];
        size--;
    }
    //search element in array
    public int search (int value ){
        for (int i=0;i<size;i++)
            if(arr[i]==value)
                return i;

        return -1;
    }
    //upDate value
    public void UpDate(int index,int newValue){
        if(index<0||index>=size){
            System.out.println("pad index");
            return;}
        arr[index]=newValue;
    }
    public void display(){
        System.out.println(Arrays.toString(Arrays.copyOf(arr,size)));
    }

    public static void main(String[] args) {
       MyArray arr=new MyArray(10);
       arr.insert(10);
       arr.insert(20);
       arr.insert(30);
       arr.insert(40);
       arr.insert(50);
       arr.display();

       arr.delete(4);
       arr.display();

       int index=arr.search(40);
        System.out.println(index);

       arr.UpDate(1,99);
       arr.display();

    }
}
