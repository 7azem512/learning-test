package hazem.lambda;

import java.util.List;
// ex of The Consumer Interface
public class lambdaDemo {
    public static void show(){
        List<Integer> list=List.of(1,2,3);
        for (var item:list)
            System.out.println(item);

        list.forEach(item -> System.out.println(item));
    }
    public static void main(String[] args){
        var lambdaDemo=new lambdaDemo();
        lambdaDemo.show();
    }
}
