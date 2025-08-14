package hazem;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class peekingElement {
    public static void main(String[] args) {
        List<Integer>Numbers= Arrays.asList(1,2,3,4,5);
        List<Integer>DoubledNumbers=Numbers.stream()
                .peek(num-> System.out.println("before"+num))
                .map(num->num*2)
                .peek(num-> System.out.println("after"+num))
                .toList();
        System.out.println(DoubledNumbers);


        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        List<String> filteredNames = names.stream()
                .peek(name-> System.out.println("before filtering "+name))
                .filter(name->name.length()>3)
                .peek(name-> System.out.println("after filtering "+name))
                .toList();
        System.out.println(filteredNames);
    }
}
