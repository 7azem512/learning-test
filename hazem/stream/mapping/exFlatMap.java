package hazem.stream.mapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class exFlatMap {
    public static void main(String[] args) {


    List<List<Integer>> numbers = Arrays.asList(
            Arrays.asList(1, 2, 3),
            Arrays.asList(4, 5, 6)
    );

        List<Stream<Integer>> streams = numbers.stream()
            .map(List::stream) // Convert each list to a Stream
            .collect(Collectors.toList());
        System.out.println(streams);





        List<Integer> flatList = numbers.stream()
                .flatMap(List::stream) // Flatten the streams into one
                .collect(Collectors.toList());

        System.out.println(flatList); // Output: [1, 2, 3, 4, 5, 6]

    }
}
