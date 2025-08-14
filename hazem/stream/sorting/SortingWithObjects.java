package hazem.stream.sorting;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class person{
    String name;
    int age;

    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
public class SortingWithObjects {
    public static void main(String[] args) {
        List<person>people= Arrays.asList(
                new person("Alice", 25),
                new person("Bob", 30),
                new person("Charlie", 20)
        );
        List<person>sortedByAge=people.stream()
                .sorted(Comparator.comparingInt(p->p.age))
                .collect(Collectors.toList());
        System.out.println(sortedByAge);
    }
}
