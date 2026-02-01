import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String dept;
    int salary;
    List<String> skills;

    Employee(int id, String name, String dept, int salary, List<String> skills) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.skills = skills;
    }

    @Override
    public String toString() {
        return name + " | " + dept + " | " + salary;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Aman", "IT", 70000, List.of("Java", "Spring")),
                new Employee(2, "Ravi", "HR", 40000, List.of("Recruitment")),
                new Employee(3, "Neha", "IT", 90000, List.of("Java", "Docker")),
                new Employee(4, "Pooja", "Finance", 60000, List.of("Excel", "Accounts")),
                new Employee(5, "Aman", "IT", 70000, List.of("Java", "Spring"))
        );

        // Task 1: Filter
        List<Employee> highSalary = employees.stream()
                .filter(e -> e.salary > 60000)
                .toList();

        // Task 2: Map
        List<String> names = employees.stream()
                .map(e -> e.name)
                .toList();

        // Task 3: Distinct
        List<String> uniqueNames = employees.stream()
                .map(e -> e.name)
                .distinct()
                .toList();

        // Task 4: Sorting
        List<Employee> sortedBySalaryDesc = employees.stream()
                .sorted((a, b) -> b.salary - a.salary)
                .toList();

        // Task 5: Skip + Limit
        List<Employee> secondAndThirdHighest = employees.stream()
                .sorted((a, b) -> b.salary - a.salary)
                .skip(1)
                .limit(2)
                .toList();

        // Task 6: flatMap
        Set<String> allSkills = employees.stream()
                .flatMap(e -> e.skills.stream())
                .collect(Collectors.toSet());

        // Task 7: Reduce
        int totalSalary = employees.stream()
                .map(e -> e.salary)
                .reduce(0, Integer::sum);

        // Task 8: Average Salary
        double averageSalary = employees.stream()
                .map(e -> e.salary)
                .reduce(0, Integer::sum) / (double) employees.size();

        // Task 9: groupingBy
        Map<String, List<Employee>> employeesByDept = employees.stream()
                .collect(Collectors.groupingBy(e -> e.dept));

        // Task 10: Highest paid in each department
        Map<String, Employee> highestPaidByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(e -> e.salary)),
                                Optional::get
                        )
                ));

        // Task 11: Top Skilled High Earners
        List<String> topSkills = employees.stream()
                .filter(e -> e.dept.equals("IT"))
                .filter(e -> e.salary > 60000)
                .flatMap(e -> e.skills.stream())
                .distinct()
                .sorted()
                .limit(3)
                .toList();

        // Task 12: Department Salary Report
        Map<String, Map<String, Double>> deptSalaryReport =
                employees.stream().collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    double total = list.stream().map(e -> e.salary).reduce(0, Integer::sum);
                                    double avg = total / list.size();
                                    double count = list.size();
                                    Map<String, Double> report = new HashMap<>();
                                    report.put("total", total);
                                    report.put("average", avg);
                                    report.put("count", count);
                                    return report;
                                }
                        )
                ));

        // Just to avoid unused warnings (optional prints)
        System.out.println(highSalary);
        System.out.println(names);
        System.out.println(uniqueNames);
        System.out.println(sortedBySalaryDesc);
        System.out.println(secondAndThirdHighest);
        System.out.println(allSkills);
        System.out.println(totalSalary);
        System.out.println(averageSalary);
        System.out.println(employeesByDept);
        System.out.println(highestPaidByDept);
        System.out.println(topSkills);
        System.out.println(deptSalaryReport);
    }
}
