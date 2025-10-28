package exercise_6;

// Employee.java
class Employee {
    String name;
    String jobTitle;
    double salary;
    
    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }
    
    public void updateSalary(double newSalary) {
        this.salary = newSalary;
    }
    
    public void calculateRaise(double percentage) {
        salary += salary * (percentage / 100);
    }
}

// EmployeeMain.java
public class EmployeeMain {
    public static void main(String[] args) {
        Employee emp = new Employee("claire", "janitor", 50000);
        System.out.println("Initial salary: " + emp.salary);
        emp.calculateRaise(10);
        System.out.println("After 10% raise: " + emp.salary);
    }
}
