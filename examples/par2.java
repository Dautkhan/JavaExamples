package examples;
// multiple Parametrs
public class par2 {
    static void myMethod(String fname,int age){
        System.out.println(fname + " " +"is" + " " + age);
    }
public static void main(String[] args){
    myMethod("John", 5);
    myMethod("Mike", 6);
}
}
