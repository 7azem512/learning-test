package hazem.stream.mapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
class Employee{
    String name;
    int salary;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }
}
public class MappingTranformingObjects {
    public static void main(String[] args) {
        List<Employee>employees= employees = Arrays.asList(
            new Employee("Alice",5000),
            new Employee("Bob",6000),
            new Employee("hazem",7000)
    );
            List<String>names=employees.stream()
            .map(Employee::getName)
            .collect(Collectors.toList());
        System.out.println(names);
    }


}
