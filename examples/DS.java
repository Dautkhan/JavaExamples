package examples;
public class DS {
    public void fullThrottle() { 
        System.out.println("Toyota Camry 80");
    }
    
    public void speed(int maxSpeed){
        System.out.println("Max speed is:" + maxSpeed);
    }

    public static void main(String[] args) {
        DS myCar = new DS();
        myCar.fullThrottle();
        myCar.speed(260);

    }
}
// we created a custom Main class with the class keyword
// we created fullthrottle and speed() methods in the Main class
// By using the new keyword we created with the name myCar 