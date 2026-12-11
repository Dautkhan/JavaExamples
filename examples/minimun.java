package examples;
import java.util.ArrayList;
public class minimun {
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<>();
        num.add(12);
        num.add(5);
        num.add(30);
        num.add(7);
        num.add(18);
        num.add(2);
        num.add(45);
        num.add(9);
        int sum = 0;
        int max = num.get(0);
        int min = num.get(0);
        for(int i = 0; i < num.size(); i++){
            if (num.get(i) > max){
                max = num.get(i);
            }
            if (num.get(i) < min ){
                min = num.get(i);
            }
            sum+=num.get(i);
        }
        System.out.println(sum);
        System.out.println(max);
        System.out.println(min);
    }

}