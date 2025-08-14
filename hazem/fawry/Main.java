package hazem.fawry;

public class Main {
    public static void main(String[] args) {
        cheese cheese=new cheese("cheese",100,6,false,0.2);
        biscuits biscuits=new biscuits("biscuits",150,5,false,0.7);
        TV tv=new TV("TV",5000,3,10);
        MobileScratchCard mobileScratchCard=new MobileScratchCard("Scratch Card",50,20);



        customer customer=new customer("hazem saed",1000);


        cart cart=new cart();
        cart.addItem(cheese,2);
        cart.addItem(biscuits,1);
        cart.addItem(mobileScratchCard,1);


        checkout.process(customer,cart);

    }
}
