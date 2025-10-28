package exercise_8;

// TrafficLight.java
class TrafficLight {
    String color;
    int duration;
    
    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }
    
    public void changeColor(String newColor) {
        this.color = newColor;
    }
    
    public boolean isRed() {
        return color.equals("RED");
    }
    
    public boolean isGreen() {
        return color.equals("GREEN");
    }
}

// TrafficLightMain.java
public class TrafficLightMain {
    public static void main(String[] args) {
        TrafficLight light = new TrafficLight("RED", 30);
        System.out.println("Is red? " + light.isRed());
        System.out.println("Is green? " + light.isGreen());
        
        light.changeColor("GREEN");
        System.out.println("After change - Is green? " + light.isGreen());
    }
}
