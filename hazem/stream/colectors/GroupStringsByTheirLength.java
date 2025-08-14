package hazem.stream.colectors;

import java.util.*;
import java.util.stream.Collectors;
class Employee1{
    String name;
    String department;

    public Employee1(String name, String department) {
        this.name = name;
        this.department = department;
    }
}
class Employee2{
    String name;
    int age;

    public Employee2(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class GroupStringsByTheirLength {
    public static void main(String[] args) {
        List<String>words= Arrays.asList("apple","banana","pear","cherry","grape");


        Map<Integer,List<String>>groupedByLength=words.stream()
                .collect(Collectors.groupingBy(String::length));


        Map<Integer, Long> wordCountByLength=words.stream()
                        .collect(Collectors.groupingBy(String::length,Collectors.counting()));


        Map<Integer, Set<String>>groupedByLength2=words.stream()
                .collect(Collectors.groupingBy(String::length,Collectors.toSet()));

        Map<Integer,Map<Character,List<String>>>groupedByLengthAndLetter=words.stream()
                        .collect(Collectors.groupingBy(
                                String::length,
                                Collectors.groupingBy(word->word.charAt(0))
                        ));



        Map<Integer,List<String>>groupingByLength3=words.stream()
                        .collect(Collectors.groupingBy(
                                String::length,
                                TreeMap::new,
                                Collectors.toList()
                        ));
        Map<Integer,List<String>>groupedByLengthUpperCase=words.stream()
                        .collect(Collectors.groupingBy(
                                String::length,
                                Collectors.mapping(String::toUpperCase,Collectors.toList())
                        ));

        List<Employee1> employees=Arrays.asList(
                new Employee1("Alice", "HR"),
                new Employee1("Bob", "Engineering"),
                new Employee1("Charlie", "Engineering"),
                new Employee1("Anna", "HR"),
                new Employee1("Brian", "Sales")
        );

        Map<String,List<Employee1>>groupedByDepartment=employees.stream()
                        .collect(Collectors.groupingBy(emp->emp.department));
        groupedByDepartment.forEach((department, emps)->{
            System.out.println(department+": " +emps.stream()
                    .map(e->e.name)
                    .collect(Collectors.joining(", ")));
        });

            List<Employee2> employees2 = Arrays.asList(
                    new Employee2("Alice", 28),
                    new Employee2("Bob", 35),
                    new Employee2("Charlie", 40),
                    new Employee2("Anna", 25),
                    new Employee2("Brian", 32)
            );
            Map<Boolean,List<Employee2>> partitionedByAge=employees2.stream()
                            .collect(Collectors.partitioningBy(emp->emp.age>30));
        System.out.println("\nEmployees 30 or younger:");
        partitionedByAge.get(true).forEach(emp-> System.out.println(emp.name));

        System.out.println("\nEmployees 30 or younger:");
        partitionedByAge.get(false).forEach(emp-> System.out.println(emp.name));


        System.out.println(groupedByLength);
        System.out.println(groupedByLength);
        System.out.println(wordCountByLength);
        System.out.println(groupedByLength2);
        System.out.println(groupedByLengthAndLetter);
        System.out.println(groupingByLength3 );
        System.out.println(groupedByLengthUpperCase);


    }
}
