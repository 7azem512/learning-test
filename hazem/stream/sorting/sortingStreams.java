package hazem.stream.sorting;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class sortingStreams {
    public static void main(String[] args) {
        List<Integer>numbers= Arrays.asList(5,1,4,2,3);
        List<Integer>Sortednumbers=numbers.stream()
                .sorted((a,b)->b-a)
                .collect(Collectors.toList());
        System.out.println(Sortednumbers);
        List<Integer>Ssortednumbers=numbers.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(Ssortednumbers);
    }
}
