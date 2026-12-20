import java.util.*;

class Employee {
    String name;
    int salary;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] employees = new Employee[n];
        double totalSalary = 0;

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int salary = sc.nextInt();
            employees[i] = new Employee(name, salary);
            totalSalary += salary;
        }

        double average = totalSalary / n;

        for (Employee e : employees) {
            if (e.salary > average) {
                System.out.println(e.name);
            }
        }
        sc.close();
    }
}