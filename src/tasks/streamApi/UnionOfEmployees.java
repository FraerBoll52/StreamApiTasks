package tasks.streamApi;

import tasks.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
//Даны два списка сотрудников (List<Employee>).
// Необходимо объединить их и сгруппировать по отделам,
// но вместо списка сотрудников получить среднюю зарплату по каждому отделу.
// Результат: Map<String, Double>.
public class UnionOfEmployees {
    public static void main(String[] args) {
        List<Employee> teamA = Arrays.asList(
                new Employee("Alice", "Engineering", 75000),
                new Employee("Bob", "Engineering", 80000)
        );
        List<Employee> teamB = Arrays.asList(
                new Employee("Charlie", "HR", 60000),
                new Employee("Diana", "Engineering", 82000),
                new Employee("Eve", "HR", 65000)
        );
        Map<String, Double> result = Stream.concat(teamA.stream(), teamB.stream())
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
    }
}
