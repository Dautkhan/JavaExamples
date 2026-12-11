package examples;
import java.util.ArrayList;
public class esep {
    public static void main(String[] args) {
        ArrayList <Integer> num = new ArrayList<>();
        num.add(5);
        num.add(10);
        num.add(15);
        num.add(20);
        num.add(25);
        for(int i = 4; i >= 0; i--){
            if(num.get(i) > 10){
                System.out.println(num.get(i));
            }
        }

    }
}
