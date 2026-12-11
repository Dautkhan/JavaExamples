package examples;
public class Konstructor{
    int modelYear;
    String modelName;
    public Konstructor(int year, String name){
        modelYear = year;
        modelName = name;
    }
    public static void main(String[] args){
        Konstructor myObj = new Konstructor(1969, "Mustang");
        System.out.println(myObj.modelYear + " " + myObj.modelName);
    }
}