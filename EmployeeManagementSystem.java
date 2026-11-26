import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class Employee {

    private int id;
    private String name;
    private String department;
    private int salary;

    public Employee(int id, String name, String department, int salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + department + " " + salary;
    }
}

public class EmployeeManagementSystem {

    public static Optional<Employee> findEmployeeById(List<Employee> employees, int id) {

        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return Optional.of(employee);
            }
        }

        return Optional.empty();
    }

    public static void main(String[] args) {

        Employee employee1 = new Employee(1, "Alice", "IT", 45000);
        Employee employee2 = new Employee(2, "John", "HR", 35000);
        Employee employee3 = new Employee(3, "Emma", "Finance", 50000);
        Employee employee4 = new Employee(4, "David", "IT", 55000);

        List<Employee> employees = new ArrayList<>();

        employees.add(employee1);
        employees.add(employee2);
        employees.add(employee3);
        employees.add(employee4);

        employees.forEach(System.out::println);

        Optional<Employee> foundEmployee = findEmployeeById(employees, 10);

        foundEmployee.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Employee not found")
        );
    }
}