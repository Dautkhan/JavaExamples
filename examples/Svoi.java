package examples;
public class Svoi {
    int modelYear;
    String modelName;
    public Svoi( int year, String model ){
        this.modelYear = year;
        this.modelName = model;
    }
    public static void main(String[] args){
        Svoi myCar = new Svoi(2024, "Toyota");
        System.out.println(myCar.modelYear+  " " + myCar.modelName);

    }
}
