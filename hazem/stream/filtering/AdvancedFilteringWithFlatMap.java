package hazem.stream.filtering;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AdvancedFilteringWithFlatMap {
    public static void main(String[] args) {
        List<List<Integer>>nestedLists= Arrays.asList(
                Arrays.asList(1,2,3),
                Arrays.asList(4,5,6),
                Arrays.asList(7,8,9)
        );
        List<Integer>EvenNumbers=nestedLists.stream()
                .flatMap(List::stream)
                .filter(n->n%2==0)
                .collect(Collectors.toList());
        System.out.println(EvenNumbers);


        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        numbers.parallelStream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);
    }
}
