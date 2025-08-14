package hazem.lambda;

import java.util.List;
import java.util.function.Consumer;

public class LambdasDemo2 {
    public static void show (){
        List<String> list=List.of("a","b","c");
        Consumer<String> print=item -> System.out.println(item);
        Consumer<String> PrintUpperCase=item-> System.out.println(item.toUpperCase());

        list.forEach(print.andThen(PrintUpperCase));

    }
    public static void main(String[] args){
        var LambdasDemo2=new LambdasDemo2();
        LambdasDemo2.show();
    }
}
