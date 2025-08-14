package hazem.dataStucture;

class node{
    int data;
    node next;

    public node(int data) {
        this.data = data;
        this.next = null;
    }
}
public class myLinkedList {
   private node frist,last ;
   private int size;

    public myLinkedList() {
        this.frist = null;
        this.last = null;
        this.size = 0;
    }
    //insert frist
    public void insertFrist(int newElement){
        node newNode = new node(newElement);
        if(frist==null)
            frist=last=newNode;
        else {
            newNode.next=frist;
            frist=newNode;
        }
        size++;
    }
    //insert last
    public void insretLast(int newElement){
        node newNode=new node(newElement);
        if(frist==null)
            frist=last=newNode;
        else {
            newNode.next=last;
            last=newNode;
        }
        size++;
    }
    //insert in position
    public void insertInPosition(int newElement,int position){
        if (position<0||position>size){
            System.out.println("pad position !");
            return;
        }
        if (position==0){
            insertFrist(newElement);
            return;
        }
        if (position==size){
            insretLast(newElement);
            return;
        }
        node newNode=new node(newElement);
        node temp=frist;


        for(int i=0;i<position-1;i++)
            temp.next=newNode;


        newNode.next=temp.next;
        temp.next=newNode;
        size++;
    }
    //delete
    public void delete(int key){
        if(frist==null)return;
        if (frist.data==key){
            frist=frist.next;
            if (frist==null)last=null;
            size--;
            return;
        }
        node temp=frist;
        while (temp.next!=null&&temp.next.data!=key)
            temp=temp.next;
        if (temp.next!=null) {
            if (temp.next == last)
                last = temp;
            temp.next=temp.next.next;
            size--;
         }
    }
    //search
    public boolean search(int key){
        node temp=frist;
        while (temp.next!=null){
            if (temp.data==key)return true;
            temp=temp.next;
        }
        return false;
    }
    //update old value
    public void update(int oldValue,int newValue){
        node temp=frist;
        while (temp!=null){
            if (temp.data==oldValue){
                temp.data=newValue;
                return;
            }
            System.out.println("not found");
        }
 }
 //reverse

public void reverse(){
        node prev=null,current=frist,next;
        last=frist;
        while (current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        frist=prev;
}

    public int getSize() {
        return size;
    }
    public void printList(){
        node temp=frist;
        while (temp!=null){
            System.out.println(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        myLinkedList list = new myLinkedList();

        // إضافة عناصر
        list.insretLast(10);
        list.insretLast(20);
        list.insretLast(30);
        list.insertFrist(40);
        list.insertInPosition(15,2);


        list.printList();
        System.out.println("First: " + list.frist.data + ", Last: " + list.last.data);


        list.delete(20);

        list.printList();
        System.out.println("First: " + list.frist.data + ", Last: " + list.last.data);


        System.out.println( list.search(10));
        System.out.println( list.search(50));


        list.update(15, 99);
        list.printList();


        list.reverse();
        list.printList();
        System.out.println("First: " + list.frist.data + ", Last: " + list.last.data);


        System.out.println(list.getSize());
    }
}
