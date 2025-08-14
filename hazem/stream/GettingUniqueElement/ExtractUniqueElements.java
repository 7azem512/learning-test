package hazem.stream.GettingUniqueElement;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExtractUniqueElements {
    public static void main(String[] args) {
        List<Integer>numbers= Arrays.asList(1,2,2,3,4,4,5);
        List<Integer>UniqueNumbers=numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(UniqueNumbers);


        List<String>words=Arrays.asList("apple", "banana", "apple", "orange", "banana");
        List<String>uniqueWords=words.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(uniqueWords);

        List<Integer>Numbers2=Arrays.asList(5, 3, 3, 1, 4, 2, 2, 1);
        List<Integer>uniqueSortedNumbers=Numbers2.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(uniqueSortedNumbers);

    }
}
