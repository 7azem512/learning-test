package hazem.stream.filtering;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilteringStringWithSpecificCriteria {
    public static void main(String[] args) {
        List<String>names= Arrays.asList("Alice","Bob","Anna","Hazem");
        List<String>FilteredNames=names.stream()
                .filter(name->name.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println(FilteredNames);
    }
}
