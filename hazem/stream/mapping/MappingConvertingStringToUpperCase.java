package hazem.stream.mapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MappingConvertingStringToUpperCase {
    public static void main(String[] args) {
        List<String>names= Arrays.asList("alice","bob","hazem");
        List<String>UpperCaseNames=names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(UpperCaseNames);
    }
}
