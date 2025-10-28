package exercise_2;

// Dog.java
class Dog {
    String name;
    String breed;
    
    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
}

// DogMain.java
public class DogMain {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Boogy", "Chihuahua");
        Dog dog2 = new Dog("Scrub", "Golden Retriever");
        
        System.out.println("Before update:");
        System.out.println("Dog 1: " + dog1.name + " - " + dog1.breed);
        System.out.println("Dog 2: " + dog2.name + " - " + dog2.breed);
        
        dog1.setName("Rocky");
        dog2.setBreed("Labrador");
        
        System.out.println("After update:");
        System.out.println("Dog 1: " + dog1.name + " - " + dog1.breed);
        System.out.println("Dog 2: " + dog2.name + " - " + dog2.breed);
    }
}