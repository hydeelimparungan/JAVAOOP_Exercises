package exercise_10;
// Student.java
import java.util.ArrayList;

class Student {
    String name;
    String grade;
    ArrayList<String> courses;
    
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }
    
    public void addCourse(String course) {
        courses.add(course);
    }
    
    public void removeCourse(String course) {
        courses.remove(course);
    }
}

// StudentMain.java
public class StudentMain {
    public static void main(String[] args) {
        Student student = new Student("Tom", "A");
        student.addCourse("Math");
        student.addCourse("Science");
        student.removeCourse("Math");
        
        System.out.println("Courses: " + student.courses);
    }
}