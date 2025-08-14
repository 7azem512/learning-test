package hazem.stream.reducingStreams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumOfNambers {
    public static void main(String[] args) {
        List<Integer>numbers= Arrays.asList(1,2,3,4,5);
  int sum=numbers.stream()
                .reduce(0,(a,b)->a+b);
        System.out.println(sum);


        Optional<Integer> sum2=numbers.stream().reduce((a,b)->a+b);
        sum2.ifPresent(System.out::println);

        List<Integer>numbers2=Arrays.asList(10,20,30,50,40);
        int max=numbers2.stream().reduce(Integer.MIN_VALUE,(a,b)->b>a?b:a);
        System.out.println(max);


        List<String>strings=Arrays.asList("Hello", "World", "Java");
        String result =strings.stream().reduce("",(a,b)->a+" "+b);
        System.out.println(result);

    }
}
