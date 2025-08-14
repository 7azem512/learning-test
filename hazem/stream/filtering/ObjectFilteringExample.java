package hazem.stream.filtering;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class person{
    String name;
    int age;

    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
public class ObjectFilteringExample {
    public static void main(String[] args) {
        List<person>people= Arrays.asList(
                new person("Alice",25),
                new person("Bob",17),
                new person("charlie",20)
        );
        List<person>adults=people.stream()
                .filter(person -> person.getAge()>=18)
                .collect(Collectors.toList());
        adults.forEach(person -> System.out.println(person.getName()));
    }
}
