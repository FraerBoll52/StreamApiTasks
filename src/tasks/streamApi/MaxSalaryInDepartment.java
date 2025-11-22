package tasks.streamApi;

import tasks.Employee;

import java.util.*;
import java.util.stream.Collectors;
//Дан список сотрудников (List<Employee>), где у сотрудника есть поля name (String), department (String) и salary (int).
// Необходимо найти сотрудника с максимальной зарплатой в каждом отделе. Результат: Map<String, Employee>.
public class MaxSalaryInDepartment {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Engineering", 75000),
                new Employee("Bob", "Engineering", 80000),
                new Employee("Charlie", "HR", 60000),
                new Employee("Diana", "HR", 65000),
                new Employee("Eve", "Engineering", 82000)
        );
        Map<String, Employee> result = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen( //используем чтобы добраться до значения внутри Optional
                                Collectors.maxBy(Comparator.comparingInt(Employee::getSalary)),
                                Optional::get // Извлекаем Employee из Optional
                        )));

    }
}
