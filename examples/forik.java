package examples;
import java.util.ArrayList;

public class forik {
    public static void main(String[] args) {
        ArrayList <Integer> num = new ArrayList<>();
        for ( int i = 1; i <=10; i++){
            if (i % 2 == 0){
                num.add(i);
            }
        }
    System.out.println(num);
    }
}
