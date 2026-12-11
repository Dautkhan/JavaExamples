package Encapsulation;
import java.util.*;

public class hh {
    public static void main(String[] args) {
        ArrayList<String> shooping = new ArrayList<>();
        shooping.add("salt");
        shooping.add("egs");
        shooping.add("salt");

        System.out.println(shooping.get(1));
        System.out.println(shooping.size());
        HashSet <String> set = new HashSet<>();
        set.add("Milk");
        set.add("Milk");
        set.add("None");

        System.out.println(set.contains("Milk"));
        System.out.println(set.size());

        
        

    }
    

}
