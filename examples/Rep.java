package examples;
public class Rep {
    int agelion;
    String namelion;
    public Rep(int age, String lion){
        this.agelion = age;
        this.namelion = lion;
    }
    public static void main(String[] args) {
        Rep myLion = new Rep(5,"Mufasa");
        System.out.println(myLion.agelion + " " + myLion.namelion);
    }
}
