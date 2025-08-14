package hazem.stream.mapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MappngGettingStringLengths {
    public static void main(String[] args) {
        List<String>word= Arrays.asList("apple","banana","cherry");
        List<Integer>length=word.stream()
                .map(String::length)
                .collect(Collectors.toList());
        System.out.println(length);
    }
}
