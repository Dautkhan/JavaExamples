package examples;
import java.util.ArrayList;
public class ex {
    public static void main(String[] args) {
        ArrayList <Integer> num = new ArrayList<>();
        for(int i = 1; i <=20; i++){
            num.add(i);
        }

        for(int i = 0; i < num.size(); i++){
            if (num.get(i) % 3 ==0){
                System.out.println(num.get(i));
            }
        }
        
    }
}
