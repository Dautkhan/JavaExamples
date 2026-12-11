package examples;
import java.util.HashMap;
public class hashmap {
    public static void main(String[] args) {
        HashMap<String, String> user = new HashMap<>();
        user.put("name", "Dautkhan");
        user.put("language", "Java");

        System.out.println(user.get("name"));

    }
}
