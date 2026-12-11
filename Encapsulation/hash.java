package Encapsulation;
import java.util.*;
public class hash {
    public static void main(String[] args) {
        HashMap <String, Integer> products = new HashMap<>();
        
        products.put("Milk", 780);
        products.put("Bread", 200);
        products.put("egs", 1000);

        System.out.println(products.get("Milk"));
        System.out.println(products.get("Cheeze"));
        if (products.containsKey("Bread")){
            System.out.println("Yes, bread have, price: " + products.get("Bread"));
        }
        else{
            System.out.println("Sorry, bread is not in store ");
        }

        if(products.containsKey("Cheeze'")){
            System.out.println("Yes, Cheeze have, price: " + products.get("Cheeze"));
        }
        else{
             System.out.println("Sorry, Cheeze  is not in store ");
        }

        int sugarPrice = products.getOrDefault("sugar", -1);
        System.out.println(sugarPrice);



    }
}
