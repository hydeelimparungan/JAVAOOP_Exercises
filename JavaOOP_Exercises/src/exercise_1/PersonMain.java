package exercise_1;

// Minimal Person class
class SimplePerson {
    String name;
    int age;
    
    public SimplePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

// Minimal main class
public class PersonMain {
    public static void main(String[] args) {
        // Create two persons
        SimplePerson person1 = new SimplePerson("Lyka", 25);
        SimplePerson person2 = new SimplePerson("Mae", 16);
        
        // Print their information
        System.out.println("Person 1: " + person1.name + ", " + person1.age + " years old");
        System.out.println("Person 2: " + person2.name + ", " + person2.age + " years old");
    }
}