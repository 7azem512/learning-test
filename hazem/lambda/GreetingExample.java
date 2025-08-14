package hazem.lambda;

public class GreetingExample {
    public static void main(String []args){
        int number =10;
        Grerting greet= (name)-> System.out.println("Hello, "+ name+ "The number is:"+number);
        greet.sayHello("hazem");
        greet.sayHello("saed");
    }

}
