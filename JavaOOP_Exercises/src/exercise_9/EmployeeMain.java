package exercise_9;
// Employee.java
import java.time.Year;

class Employee {
    String name;
    double salary;
    int hireYear;
    
    public Employee(String name, double salary, int hireYear) {
        this.name = name;
        this.salary = salary;
        this.hireYear = hireYear;
    }
    
    public int calculateYearsOfService() {
        return Year.now().getValue() - hireYear;
    }
}

// EmployeeMain.java
public class EmployeeMain {
    public static void main(String[] args) {
        Employee emp = new Employee("Bob", 60000, 2018);
        System.out.println("Years of service: " + emp.calculateYearsOfService());
    }
}
