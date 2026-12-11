package examples;
// Vreate a Class Const
public class Const {
    int x; // create a class attribute
    // create a class constructor for the Const class
    public Const() {
        x = 5; 
    }
    public static void main(String[] args){
        Const myObj = new Const(); // create an object of class Const
        System.out.println(myObj.x);
    }
}
