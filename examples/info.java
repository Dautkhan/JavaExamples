package examples;
import java.util.HashMap;
public class info {
    public static void main(String[] args) {
        HashMap<String, String> students = new HashMap<>();
        
        students.put("name","Dautkhan");
        students.put("city", "Almaty");
        students.put("language", "Java");
        
        System.out.println(students.get("name"));
        System.out.println(students.get("city"));
        
    }
}
