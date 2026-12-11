package examples;
public class string {
    public static void main(String[] args){
        String txt = "Hello world";
        System.out.println(txt.toUpperCase());
        System.out.println(txt.toLowerCase());
        // part 2
        String t = "Please locate where 'locate' occurs";
        System.out.println(t.indexOf("locate"));

        String tx = "Hello";
        System.out.println(tx.charAt(0));
        System.out.println(tx.charAt(4));

        String txt1 = "Hello";
        String txt2 = "Hello";
        String txt3 = "Greatings";
        String txt4 = "Great things";

        System.out.println(txt1.equals(txt2));
        System.out.println(txt3.equals(txt4));
    }
}
