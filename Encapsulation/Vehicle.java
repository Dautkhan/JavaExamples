package Encapsulation;

public class Vehicle {
    protected String brand = "Ford";
    public void honk(){
       System.out.println("Tuut, tuut!");
    }
}
class Car extends Vehicle{
    private String modelName = "Mustang";
    public static void main(String[] args) {
        // create a myCar object
        Car myCar = new Car();

        myCar.honk();
        System.out.println(myCar.brand + " " + myCar.modelName);
    }
}
