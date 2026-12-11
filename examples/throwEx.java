package examples;

import java.util.Scanner;
public class throwEx {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = in.nextLine();

        try{
            if(name.length () < 2) throw new Throwable ("Error length less than 2 ");
            System.out.println("Hello" + " " + name + "!");
        }

        catch (Throwable ex){
            System.out.println("An errror has occured: " + ex.getMessage());

        }
}
}
