package hazem.stream.mapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MappingTransformingNumbers {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);


        List<Integer> updatedNumbers = numbers.stream()
                .map(n -> n + 10)
                .collect(Collectors.toList());


        System.out.println(updatedNumbers);
    }
}

