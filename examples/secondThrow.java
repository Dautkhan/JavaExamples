package examples;

import java.util.Scanner;

public class secondThrow {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter variable: ");
        String name = in.nextLine();

        try {
            if (name.length() < 2) {
                throw new Throwable("Length must be at least 2");
            }

            System.out.println("Right len: " + name);
        }
        catch (Throwable er) {
            System.out.println("Error: " + er.getMessage());
        }
    }
}