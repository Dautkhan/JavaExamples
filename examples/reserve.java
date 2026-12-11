package examples;
import java.util.ArrayList;

public class reserve {
    public static void main(String[] args) {
        ArrayList <Integer> num = new ArrayList<>();
        for (int i = 0; i <=20; i++){
            num.add(i);
        }
        for (int i = 20; i >=1; i--){
            System.out.println(num.get(i));
        }
    }
}

