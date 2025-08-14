package hazem.stream;

import java.util.stream.Stream;

public class FristStream {
        public static void show1(){
            var stream = Stream.generate(()->Math.random());
            stream.limit(3).forEach(n -> System.out.println(n));
            Stream.iterate(1,n->n+1)
                    .limit(10)
                    .forEach(n-> System.out.println(n));


        }
}
